package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b2[] f433759d;

    static {
        b2[] b2VarArr = {new b2("ICON_EXPOSE", 0, 1), new b2("ICON_CLICK", 1, 2)};
        f433759d = b2VarArr;
        wh5.b.a(b2VarArr);
    }

    public b2(String str, int i16, int i17) {
    }

    public static b2 valueOf(String str) {
        return (b2) Enum.valueOf(b2.class, str);
    }

    public static b2[] values() {
        return (b2[]) f433759d.clone();
    }
}
