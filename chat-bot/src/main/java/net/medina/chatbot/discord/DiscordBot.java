package net.medina.chatbot.discord;

import com.zgamelogic.discord.annotations.DiscordController;
import com.zgamelogic.discord.annotations.DiscordMapping;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.medina.chatbot.agents.EbankAIAgent;
import org.springframework.ai.chat.prompt.Prompt;

@DiscordController
public class DiscordBot {
    private EbankAIAgent agent;


    public DiscordBot(EbankAIAgent agent) {
        this.agent = agent;
    }
    @DiscordMapping
    private void perform(MessageReceivedEvent event){
        System.out.println(event);
        if(event.getAuthor().isBot())return;
        String query = event.getMessage().getContentRaw();
        String response = agent.chat(new Prompt(query));
        event.getChannel().sendMessage(response).queue();
    }
}
