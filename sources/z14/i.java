package z14;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f441082d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f441083e;

    /* renamed from: f, reason: collision with root package name */
    public static final i f441084f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ i[] f441085g;

    static {
        i iVar = new i("Empty", 0);
        f441082d = iVar;
        i iVar2 = new i("Fake", 1);
        f441083e = iVar2;
        i iVar3 = new i("Uploading", 2);
        i iVar4 = new i("Normal", 3);
        f441084f = iVar4;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4};
        f441085g = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f441085g.clone();
    }
}
