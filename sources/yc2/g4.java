package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class g4 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ g4[] f433900d;

    static {
        g4[] g4VarArr = {new g4("VR_MODE_ICON_EXPOSE", 0, 1), new g4("VR_MODE_ICON_CLICK", 1, 2), new g4("VR_BUBBLE_TIP_EXPOSE", 2, 3), new g4("VR_BUBBLE_TIP_CLOSE", 3, 4), new g4("VR_MODE_ENTER", 4, 5), new g4("VR_MODE_TOUCH", 5, 6), new g4("VR_GUIDE_EXPOSE", 6, 7)};
        f433900d = g4VarArr;
        wh5.b.a(g4VarArr);
    }

    public g4(String str, int i16, int i17) {
    }

    public static g4 valueOf(String str) {
        return (g4) Enum.valueOf(g4.class, str);
    }

    public static g4[] values() {
        return (g4[]) f433900d.clone();
    }
}
