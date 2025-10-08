package zh1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ k[] f444802d;

    static {
        k[] kVarArr = {new k("NONE", 0, -1), new k("EXPAND", 1, 0), new k("COLLAPSED_LEFT", 2, 1), new k("COLLAPSED_RIGHT", 3, 2), new k("DRAGGING", 4, 3)};
        f444802d = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16, int i17) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f444802d.clone();
    }
}
