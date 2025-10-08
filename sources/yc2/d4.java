package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d4 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d4[] f433834d;

    static {
        d4[] d4VarArr = {new d4("NO_EXPOSURE", 0, 0), new d4("EXPOSURE", 1, 1)};
        f433834d = d4VarArr;
        wh5.b.a(d4VarArr);
    }

    public d4(String str, int i16, int i17) {
    }

    public static d4 valueOf(String str) {
        return (d4) Enum.valueOf(d4.class, str);
    }

    public static d4[] values() {
        return (d4[]) f433834d.clone();
    }
}
