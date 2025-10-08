package zf1;

import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import org.chromium.net.NetError;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class q {

    /* renamed from: e, reason: collision with root package name */
    public static final q f444585e;

    /* renamed from: f, reason: collision with root package name */
    public static final q f444586f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ q[] f444587g;

    /* renamed from: d, reason: collision with root package name */
    public final int f444588d;

    static {
        q qVar = new q("kType_Unknown", 0, NetError.ERR_CERT_COMMON_NAME_INVALID);
        f444585e = qVar;
        q qVar2 = new q("kType_DestPhoneFromPhone", 1, 200);
        q qVar3 = new q("kType_SrcPhoneToPhone", 2, 201);
        q qVar4 = new q("kType_DestPcFromPhone", 3, 202);
        q qVar5 = new q("kType_SrcPhoneToPc", 4, 203);
        q qVar6 = new q("kType_DestPhoneFromPc", 5, 204);
        q qVar7 = new q("kType_SrcPcToPhone", 6, 205);
        q qVar8 = new q("kType_DestPhoneOldRestoreFromPc", 7, 206);
        q qVar9 = new q("kType_SrcPcOldRestoreToPhone", 8, 207);
        q qVar10 = new q("kType_DestPcFromPhone_Import", 9, 208);
        q qVar11 = new q("kType_DestPhoneFromPhone_Old", 10, 250);
        f444586f = qVar11;
        q[] qVarArr = {qVar, qVar2, qVar3, qVar4, qVar5, qVar6, qVar7, qVar8, qVar9, qVar10, qVar11, new q("kType_DestPhoneFromPhone_UI", 11, 300), new q("kType_SrcPhoneToPhone_UI", 12, 301), new q("kType_DestPcFromPhone_UI", 13, 302), new q("kType_SrcPhoneToPc_UI", 14, 303), new q("kType_DestPhoneFromPc_UI", 15, 304), new q("kType_SrcPcToPhone_UI", 16, 305), new q("kType_SrcPcOldRestoreToPhone_UI", 17, ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE), new q("kType_DestPcFromPhone_Import_UI", 18, ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR)};
        f444587g = qVarArr;
        wh5.b.a(qVarArr);
    }

    public q(String str, int i16, int i17) {
        this.f444588d = i17;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f444587g.clone();
    }
}
