package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b3 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b3[] f433760d;

    static {
        b3[] b3VarArr = {new b3("NET_SPEED_LOW_EXPOSE", 0, 1), new b3("NET_SPEED_LOW_CLICK", 1, 2)};
        f433760d = b3VarArr;
        wh5.b.a(b3VarArr);
    }

    public b3(String str, int i16, int i17) {
    }

    public static b3 valueOf(String str) {
        return (b3) Enum.valueOf(b3.class, str);
    }

    public static b3[] values() {
        return (b3[]) f433760d.clone();
    }
}
