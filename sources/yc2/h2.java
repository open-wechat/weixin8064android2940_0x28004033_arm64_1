package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class h2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ h2[] f433931d;

    static {
        h2[] h2VarArr = {new h2("SHOW", 0, 1), new h2("CLICK_GO_FINDER", 1, 2), new h2("CLICK_GIFT", 2, 3)};
        f433931d = h2VarArr;
        wh5.b.a(h2VarArr);
    }

    public h2(String str, int i16, int i17) {
    }

    public static h2 valueOf(String str) {
        return (h2) Enum.valueOf(h2.class, str);
    }

    public static h2[] values() {
        return (h2[]) f433931d.clone();
    }
}
