package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class j4 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ j4[] f434053d;

    static {
        j4[] j4VarArr = {new j4("RED_PACKET_OVER_INTERCEPT_UI", 0, 0), new j4("RED_PACKET_ONLY_PART_USER_INTERCEPT_UI", 1, 1), new j4("RED_PACKET_EXPIRED_NOTIFY", 2, 2), new j4("RED_PACKET_ONLY_WX_ROLE", 3, 3)};
        f434053d = j4VarArr;
        wh5.b.a(j4VarArr);
    }

    public j4(String str, int i16, int i17) {
    }

    public static j4 valueOf(String str) {
        return (j4) Enum.valueOf(j4.class, str);
    }

    public static j4[] values() {
        return (j4[]) f434053d.clone();
    }
}
