package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class z1 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ z1[] f434731d;

    static {
        z1[] z1VarArr = {new z1("CLOSE_SEND_GIFT_BY_MORE", 0, 1), new z1("OPEN_SEND_GIFT_BY_MORE", 1, 2)};
        f434731d = z1VarArr;
        wh5.b.a(z1VarArr);
    }

    public z1(String str, int i16, int i17) {
    }

    public static z1 valueOf(String str) {
        return (z1) Enum.valueOf(z1.class, str);
    }

    public static z1[] values() {
        return (z1[]) f434731d.clone();
    }
}
