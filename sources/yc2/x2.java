package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class x2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ x2[] f434686d;

    static {
        x2[] x2VarArr = {new x2("ORDINARY_LAUNCH_UI", 0, 1), new x2("INNER_NOTICE_TIME_LAUNCH_UI", 1, 2), new x2("RETURN_LIVE_ROOM", 2, 3)};
        f434686d = x2VarArr;
        wh5.b.a(x2VarArr);
    }

    public x2(String str, int i16, int i17) {
    }

    public static x2 valueOf(String str) {
        return (x2) Enum.valueOf(x2.class, str);
    }

    public static x2[] values() {
        return (x2[]) f434686d.clone();
    }
}
