package net.medina.chatbot.telegram;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import net.medina.chatbot.agents.EbankAIAgent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.api.methods.ActionType;
import org.telegram.telegrambots.meta.api.methods.send.SendChatAction;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.PhotoSize;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

import java.util.List;

@Component
public class TelegramBot extends TelegramLongPollingBot {

    @Value("${telegram.token}")
    private String botToken;

    private EbankAIAgent agent;

    public TelegramBot(EbankAIAgent agent) {
        this.agent = agent;
    }

    @PostConstruct
    public void registerBot() {
        try {
            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            botsApi.registerBot(this);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'enregistrement du bot Telegram", e);
        }
    }

    @Override
    public String getBotUsername() {
        return "ebankbot"; // ou le nom de ton bot
    }

    @Override
    public String getBotToken() {
        return botToken;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (!update.hasMessage()) {
            return;
        }

        Long chatId = update.getMessage().getChatId();
        String text = update.getMessage().hasText() ? update.getMessage().getText() : "";
        List<PhotoSize> photos = update.getMessage().getPhoto();

        // Indicateur "en train d'écrire..." (sendTypingQuestion)
        sendTypingAction(chatId);

        // Construction du Prompt (texte + éventuelles photos conservées dans l'exemple de la vidéo)
        UserMessage userMessage = new UserMessage(text);
        Prompt prompt = new Prompt(List.of(userMessage));

        String response = agent.chat(prompt);

        SendMessage message = new SendMessage();
        message.setChatId(String.valueOf(chatId));
        message.setText(response);

        try {
            execute(message);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'envoi de la réponse Telegram", e);
        }
    }

    private void sendTypingAction(Long chatId) {
        SendChatAction action = new SendChatAction();
        action.setChatId(String.valueOf(chatId));
        action.setAction(ActionType.TYPING);
        try {
            execute(action);
        } catch (Exception ignored) {
        }
    }
}