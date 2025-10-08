package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a1 {

    /* renamed from: e, reason: collision with root package name */
    public static final a1 f433727e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a1[] f433728f;

    /* renamed from: d, reason: collision with root package name */
    public final long f433729d;

    static {
        a1 a1Var = new a1("PROFILE_LIVE_BTN_EXPOSE", 0, 1L);
        a1 a1Var2 = new a1("PROFILE_LIVE_BTN_CLICK", 1, 2L);
        a1 a1Var3 = new a1("LIVE_ENTER_UI", 2, 3L);
        a1 a1Var4 = new a1("LIVE_BTN_CLICK", 3, 4L);
        f433727e = a1Var4;
        a1[] a1VarArr = {a1Var, a1Var2, a1Var3, a1Var4, new a1("LIVE_EXCHANGE_CAMERA", 4, 5L), new a1("LIVE_COMMERCE", 5, 6L), new a1("LIVE_EDIT_COVER", 6, 7L), new a1("LIVE_DESCRIPTION", 7, 8L), new a1("LIVE_POI", 8, 9L), new a1("LIVE_RULE", 9, 10L), new a1("LIVE_TIMER", 10, 11L), new a1("LIVE_SUCCESS", 11, 12L), new a1("LIVE_OUT", 12, 13L), new a1("LIVE_CLICK_BTN_MENU", 13, 14L), new a1("LINKMIC_SWITCH", 14, 15L), new a1("GIFT_SWITCCH", 15, 16L), new a1("GAME_LIVE", 16, 18L), new a1("LIVE_AUDIO_MODE", 17, 20L), new a1("ANCHOR_MUSIC_BEFORE_LIVE", 18, 21L), new a1("ANCHOR_MUTE", 19, 22L), new a1("LIVE_BEAUTY", 20, 23L), new a1("LIVE_LIKE", 21, 24L), new a1("MINI_GAME_LIVE", 22, 25L), new a1("NET_SPEED_LOW", 23, 26L), new a1("MAKEUP", 24, 28L), new a1("FANS_CLUB", 25, 27L), new a1("MENTION", 26, 28L), new a1("PROMOTE", 27, 29L), new a1("MORE_ATION", 28, 31L), new a1("RECOMMEND_SETTING", 29, 32L), new a1("RECOMMEND_ENABLE", 30, 33L), new a1("SING_SONG_BTN", 31, 34L), new a1("AUDIO_BG_OPERATION", 32, 35L), new a1("ANCHOR_LIVE_PATH", 33, 36L), new a1("ANCHOR_BEFORE_LIVE_MENU", 34, 37L), new a1("LIVE_RED_DOT", 35, 38L), new a1("ANCHOR_STICKER", 36, 39L), new a1("ANCHOR_SCREEN_EFFECT", 37, 46L), new a1("ANCHOR_ELEMENT", 38, 40L), new a1("ANCHOR_SKIN_SEG", 39, 41L), new a1("ANCHOR_GO_BUY_COMPONENT", 40, 42L), new a1("ANCHOR_LIVE_MODE_ACTION", 41, 47L), new a1("ANCHOR_BG_MUSIC_PANEL", 42, 48L), new a1("ANCHOR_LIVE_CHATROOM_LUCKY_PACKET", 43, 49L), new a1("ANCHOR_LIVE_GUIDE_DESC", 44, 50L), new a1("ANCHOR_LIVE_NOTICE_TRIGGER", 45, 51L), new a1("ANCHOR_LIVE_SCREEN_CAST", 46, 52L), new a1("ANCHOR_LIVE_TASK_ACTION", 47, 54L), new a1("ANCHOR_LIVE_BEFORE_WINDOW", 48, 55L), new a1("ANCHOR_START_LIVE_ACTION", 49, 60L), new a1("ANCHOR_LIVE_SIMPLE_MODE_GUIDE", 50, 61L), new a1("ANCHOR_LIVE_POST_STRENGTH_PANEL", 51, 62L), new a1("ANCHOR_LIVE_POST_VISIBILITY_ENTRANCE", 52, 63L), new a1("ANCHOR_LIVE_POST_POI_ENTRANCE", 53, 64L), new a1("ANCHOR_LIVE_POST_CHANGE_VISIBILITY", 54, 65L), new a1("ANCHOR_LIVE_POST_CHANGE_POI", 55, 66L)};
        f433728f = a1VarArr;
        wh5.b.a(a1VarArr);
    }

    public a1(String str, int i16, long j16) {
        this.f433729d = j16;
    }

    public static a1 valueOf(String str) {
        return (a1) Enum.valueOf(a1.class, str);
    }

    public static a1[] values() {
        return (a1[]) f433728f.clone();
    }

    public final long h() {
        return this.f433729d;
    }
}
