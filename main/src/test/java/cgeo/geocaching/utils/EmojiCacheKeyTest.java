package cgeo.geocaching.utils;

import org.junit.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class EmojiCacheKeyTest {

    private static EmojiUtils.EmojiCacheKey key(final String emoji) {
        return new EmojiUtils.EmojiCacheKey(48, 48, 48, 0, 40, emoji);
    }

    private static void assertDifferent(final String emoji1, final String emoji2) {
        assertThat(key(emoji1)).isNotEqualTo(key(emoji2));
    }

    @Test
    public void testSameEmojiAndSizeIsEqual() {
        assertThat(key("🧡")).isEqualTo(key("🧡"));
        assertThat(key("🧡").hashCode()).isEqualTo(key("🧡").hashCode());
    }

    @Test
    public void testEmojisWithCollidingStringHash() {
        // orange heart and grinning face share String.hashCode()
        assertThat("😀".hashCode()).isEqualTo("🧡".hashCode());
        assertDifferent("😀", "🧡");
    }

    @Test
    public void testEmojisWithSameFirstCodepoint() {
        // flags DE / DK
        assertDifferent("🇩🇪", "🇩🇰");
        // thumbs up with / without skin tone
        assertDifferent("👍", "👍🏽");
        // keycap one / digit one
        assertDifferent("1️⃣", "1");
        // heart with / without variation selector
        assertDifferent("❤", "❤️");
    }

    @Test
    public void testDifferentSizesAreDifferent() {
        final String emoji = "🧡";
        final EmojiUtils.EmojiCacheKey base = new EmojiUtils.EmojiCacheKey(48, 48, 48, 0, 40, emoji);
        assertThat(base).isNotEqualTo(new EmojiUtils.EmojiCacheKey(49, 48, 48, 0, 40, emoji));
        assertThat(base).isNotEqualTo(new EmojiUtils.EmojiCacheKey(48, 49, 48, 0, 40, emoji));
        assertThat(base).isNotEqualTo(new EmojiUtils.EmojiCacheKey(48, 48, 49, 0, 40, emoji));
        assertThat(base).isNotEqualTo(new EmojiUtils.EmojiCacheKey(48, 48, 48, 1, 40, emoji));
        assertThat(base).isNotEqualTo(new EmojiUtils.EmojiCacheKey(48, 48, 48, 0, 41, emoji));
    }
}
