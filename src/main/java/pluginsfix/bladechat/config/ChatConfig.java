package pluginsfix.bladechat.config;

import org.bukkit.configuration.file.FileConfiguration;

import java.util.List;

public record ChatConfig(
        String localMessageFormat,
        String globalMessageFormat,
        double localRadius,
        String globalPrefix,
        int globalCooldownSeconds,
        boolean globalPermissionRequired,
        boolean allowColorCodes,
        String colorPermission,
        boolean spyConsole,
        String spyFormat,
        boolean hoverEnabled,
        List<String> hoverLines,
        String clickCommand
) {
    public ChatConfig {
        hoverLines = hoverLines == null ? List.of() : List.copyOf(hoverLines);
        clickCommand = clickCommand == null ? "" : clickCommand;
    }

    public static ChatConfig fromYaml(FileConfiguration config) {
        String localFormat = config.getString("local-message-format");
        if (localFormat == null) {
            localFormat = config.getString("message-format");
        }
        return new ChatConfig(
                localFormat,
                config.getString("global-message-format"),
                config.getDouble("local-radius"),
                config.getString("global-prefix"),
                config.getInt("global-cooldown-seconds"),
                config.getBoolean("global-permission-required"),
                config.getBoolean("allow-color-codes"),
                config.getString("color-permission"),
                config.getBoolean("spy-console"),
                config.getString("spy-format"),
                config.getBoolean("hover-enabled", false),
                config.getStringList("hover-lines"),
                config.getString("click-command")
        );
    }
}
