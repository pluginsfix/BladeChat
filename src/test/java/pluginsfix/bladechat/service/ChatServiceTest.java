package pluginsfix.bladechat.service;

import org.junit.jupiter.api.Test;
import pluginsfix.bladechat.config.ChatConfig;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class ChatServiceTest {

    private static ChatConfig sampleConfig() {
        return new ChatConfig(
                "local-format",
                "global-format",
                100.0,
                "!",
                3,
                false,
                true,
                "bladechat.color",
                true,
                "spy-format",
                true,
                List.of("Игрок: %player%", "Клан: %clanchat_tag%"),
                "/msg %player% "
        );
    }

    @Test
    void shouldToggleChatMuted() {
        ChatService service = new ChatService(sampleConfig(), null, null, null);

        assertThat(service.isChatMuted()).isFalse();
        assertThat(service.toggleChatMuted()).isTrue();
        assertThat(service.isChatMuted()).isTrue();
        assertThat(service.toggleChatMuted()).isFalse();
        assertThat(service.isChatMuted()).isFalse();
    }

    @Test
    void shouldToggleSpyMode() {
        ChatService service = new ChatService(sampleConfig(), null, null, null);
        UUID uuid = UUID.randomUUID();

        assertThat(service.isSpy(uuid)).isFalse();
        assertThat(service.toggleSpy(uuid)).isTrue();
        assertThat(service.isSpy(uuid)).isTrue();
        assertThat(service.toggleSpy(uuid)).isFalse();
        assertThat(service.isSpy(uuid)).isFalse();
    }

    @Test
    void shouldSwitchChatChannels() {
        ChatService service = new ChatService(sampleConfig(), null, null, null);
        UUID uuid = UUID.randomUUID();

        assertThat(service.getChannel(uuid)).isEqualTo(ChatChannel.LOCAL);
        service.setChannel(uuid, ChatChannel.GLOBAL);
        assertThat(service.getChannel(uuid)).isEqualTo(ChatChannel.GLOBAL);
        service.setChannel(uuid, ChatChannel.LOCAL);
        assertThat(service.getChannel(uuid)).isEqualTo(ChatChannel.LOCAL);
    }

    @Test
    void shouldPreserveHoverAndClickConfiguration() {
        ChatConfig config = sampleConfig();

        assertThat(config.hoverEnabled()).isTrue();
        assertThat(config.hoverLines()).containsExactly("Игрок: %player%", "Клан: %clanchat_tag%");
        assertThat(config.clickCommand()).isEqualTo("/msg %player% ");
    }
}
