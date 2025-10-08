package zf1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    public static final n f444563e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f444564f;

    /* renamed from: g, reason: collision with root package name */
    public static final n f444565g;

    /* renamed from: h, reason: collision with root package name */
    public static final n f444566h;

    /* renamed from: i, reason: collision with root package name */
    public static final n f444567i;

    /* renamed from: m, reason: collision with root package name */
    public static final n f444568m;

    /* renamed from: n, reason: collision with root package name */
    public static final n f444569n;

    /* renamed from: o, reason: collision with root package name */
    public static final n f444570o;

    /* renamed from: p, reason: collision with root package name */
    public static final n f444571p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ n[] f444572q;

    /* renamed from: d, reason: collision with root package name */
    public final int f444573d;

    static {
        n nVar = new n("kAction_Unknown", 0, -1);
        f444563e = nVar;
        n nVar2 = new n("kAction_Start", 1, 0);
        f444564f = nVar2;
        n nVar3 = new n("kAction_Connect", 2, 1);
        f444565g = nVar3;
        n nVar4 = new n("kAction_Handshake", 3, 2);
        f444566h = nVar4;
        n nVar5 = new n("kAction_Prepare", 4, 3);
        f444567i = nVar5;
        n nVar6 = new n("kAction_DataTransfer", 5, 4);
        n nVar7 = new n("kAction_DataTransferContinue", 6, 5);
        n nVar8 = new n("kAction_DataQuickTransfer", 7, 6);
        n nVar9 = new n("kAction_Success", 8, 7);
        f444568m = nVar9;
        n nVar10 = new n("kAction_Failed", 9, 8);
        n nVar11 = new n("kAction_Stop", 10, 9);
        n nVar12 = new n("kAction_Pause", 11, 10);
        n nVar13 = new n("kAction_Other", 12, 11);
        n nVar14 = new n("kAction_Merge_Success", 13, 12);
        f444569n = nVar14;
        n nVar15 = new n("kAction_Transfer_And_Merge", 14, 13);
        n nVar16 = new n("kAction_MsgBackup", 15, 100);
        f444570o = nVar16;
        n nVar17 = new n("kAction_MsgRestore", 16, 101);
        f444571p = nVar17;
        n[] nVarArr = {nVar, nVar2, nVar3, nVar4, nVar5, nVar6, nVar7, nVar8, nVar9, nVar10, nVar11, nVar12, nVar13, nVar14, nVar15, nVar16, nVar17};
        f444572q = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16, int i17) {
        this.f444573d = i17;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f444572q.clone();
    }
}
