package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d1 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d1[] f433828d;

    static {
        d1[] d1VarArr = {new d1("EDIT_MENU_SHOW", 0, 1), new d1("EDIT_MENU_CLICK", 1, 2), new d1("EDIT_DONE", 2, 3), new d1("TOP_COMMENT_MENU_SHOW", 3, 4), new d1("TOP_COMMENT_MENU_CLICK", 4, 5)};
        f433828d = d1VarArr;
        wh5.b.a(d1VarArr);
    }

    public d1(String str, int i16, int i17) {
    }

    public static d1 valueOf(String str) {
        return (d1) Enum.valueOf(d1.class, str);
    }

    public static d1[] values() {
        return (d1[]) f433828d.clone();
    }
}
