package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e4 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ e4[] f433846d;

    static {
        e4[] e4VarArr = {new e4("WIN", 0, 1), new e4("NO_WIN", 1, 2), new e4("NO_JOIN", 2, 3)};
        f433846d = e4VarArr;
        wh5.b.a(e4VarArr);
    }

    public e4(String str, int i16, int i17) {
    }

    public static e4 valueOf(String str) {
        return (e4) Enum.valueOf(e4.class, str);
    }

    public static e4[] values() {
        return (e4[]) f433846d.clone();
    }
}
