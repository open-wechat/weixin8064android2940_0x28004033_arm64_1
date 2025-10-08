package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e3 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ e3[] f433845d;

    static {
        e3[] e3VarArr = {new e3("EXPOSE", 0, 1), new e3("CLICK", 1, 2)};
        f433845d = e3VarArr;
        wh5.b.a(e3VarArr);
    }

    public e3(String str, int i16, int i17) {
    }

    public static e3 valueOf(String str) {
        return (e3) Enum.valueOf(e3.class, str);
    }

    public static e3[] values() {
        return (e3[]) f433845d.clone();
    }
}
