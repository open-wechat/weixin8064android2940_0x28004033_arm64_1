package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d2[] f433829d;

    static {
        d2[] d2VarArr = {new d2("BY_MORE_CLOSE_GIFT", 0, 1), new d2("BY_MORE_OPEN_GIFT", 1, 2)};
        f433829d = d2VarArr;
        wh5.b.a(d2VarArr);
    }

    public d2(String str, int i16, int i17) {
    }

    public static d2 valueOf(String str) {
        return (d2) Enum.valueOf(d2.class, str);
    }

    public static d2[] values() {
        return (d2[]) f433829d.clone();
    }
}
