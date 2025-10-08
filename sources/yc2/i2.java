package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class i2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ i2[] f433985d;

    static {
        i2[] i2VarArr = {new i2("INITIATIVE", 0, 1), new i2("PASSIVE", 1, 2)};
        f433985d = i2VarArr;
        wh5.b.a(i2VarArr);
    }

    public i2(String str, int i16, int i17) {
    }

    public static i2 valueOf(String str) {
        return (i2) Enum.valueOf(i2.class, str);
    }

    public static i2[] values() {
        return (i2[]) f433985d.clone();
    }
}
