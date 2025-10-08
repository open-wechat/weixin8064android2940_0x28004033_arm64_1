package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a3 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a3[] f433734d;

    static {
        a3[] a3VarArr = {new a3("CLICK_MUSIC_ENTRANCE", 0, 1), new a3("CLICK_QQ_MUSIC", 1, 2), new a3("CLICK_GOTO_QQ_MUSIC", 2, 3)};
        f433734d = a3VarArr;
        wh5.b.a(a3VarArr);
    }

    public a3(String str, int i16, int i17) {
    }

    public static a3 valueOf(String str) {
        return (a3) Enum.valueOf(a3.class, str);
    }

    public static a3[] values() {
        return (a3[]) f433734d.clone();
    }
}
