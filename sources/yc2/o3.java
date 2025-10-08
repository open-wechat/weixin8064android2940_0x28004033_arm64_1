package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class o3 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ o3[] f434195d;

    static {
        o3[] o3VarArr = {new o3("LIVE_START_NETWORK_ERROR", 0, 1), new o3("LIVE_START_OK", 1, 2)};
        f434195d = o3VarArr;
        wh5.b.a(o3VarArr);
    }

    public o3(String str, int i16, int i17) {
    }

    public static o3 valueOf(String str) {
        return (o3) Enum.valueOf(o3.class, str);
    }

    public static o3[] values() {
        return (o3[]) f434195d.clone();
    }
}
