package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class v2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ v2[] f434639d;

    static {
        v2[] v2VarArr = {new v2("ENTRY_EXPOSED", 0, 1), new v2("ENTRY_CLICKED", 1, 2), new v2("GENERATED", 2, 3), new v2("CANCELED", 3, 4), new v2("SAVED_TO_ALBUM", 4, 5), new v2("SHARED_TO_FRIEND", 5, 6), new v2("COVER_CHANGED", 6, 7)};
        f434639d = v2VarArr;
        wh5.b.a(v2VarArr);
    }

    public v2(String str, int i16, int i17) {
    }

    public static v2 valueOf(String str) {
        return (v2) Enum.valueOf(v2.class, str);
    }

    public static v2[] values() {
        return (v2[]) f434639d.clone();
    }
}
