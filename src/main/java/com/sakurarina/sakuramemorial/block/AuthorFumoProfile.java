package com.sakurarina.sakuramemorial.block;

/**
 * Configuration holder for the Author Fumo plushie skin lookup.
 * <p>
 * {@link #AUTHOR_MINECRAFT_ID} specifies the Minecraft username whose Mojang skin
 * is fetched at runtime, falling back to the bundled pastel-sakura texture when
 * offline or unavailable.
 */
public final class AuthorFumoProfile {

    public static final String AUTHOR_MINECRAFT_ID = "SakuraRina";

    private AuthorFumoProfile() {
    }

    public static boolean isConfigured() {
        return AUTHOR_MINECRAFT_ID != null
                && !AUTHOR_MINECRAFT_ID.isBlank()
                && !"YOUR_MINECRAFT_ID_HERE".equals(AUTHOR_MINECRAFT_ID.trim());
    }
}
