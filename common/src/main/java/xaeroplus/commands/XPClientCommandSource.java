package xaeroplus.commands;

import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.network.chat.Component;

public interface XPClientCommandSource extends SuggestionContext {
    void xaeroplus$sendSuccess(Component message);

    void xaeroplus$sendFailure(Component message);
}
