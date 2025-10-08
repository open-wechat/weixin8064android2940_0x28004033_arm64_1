package zy;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class g extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f448184e = {l0.getCreateSQLs(f.f448183t, "EcsConversationRecord")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f448185d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i0 db6) {
        super(db6, f.f448183t, "EcsConversationRecord", null);
        o.g(db6, "db");
        e0 e0Var = f.f448183t;
        this.f448185d = db6;
    }

    public final boolean G0(String talker, int i16, int i17, long j16) {
        o.g(talker, "talker");
        if (!R0(talker)) {
            f fVar = new f();
            fVar.field_talker = talker;
            fVar.field_ecsUnhandledGiftCount = i16;
            fVar.field_ecsGiftRedLabelType = i17;
            fVar.field_lastHandleEcsGiftTimeStampMs = j16;
            boolean zInsert = insert(fVar);
            m2.j("MicroMsg.EcsConversationRecordStorage", "insert, talker:" + talker + ", unhandled count:" + i16 + ", red label type:" + i17 + ", last handle gift timestamp:" + j16, null);
            return zInsert;
        }
        boolean zExecSQL = execSQL("EcsConversationRecord", "UPDATE EcsConversationRecord SET ecsUnhandledGiftCount=" + i16 + ", ecsGiftRedLabelType=" + i17 + ", lastHandleEcsGiftTimeStampMs=" + j16 + " WHERE talker='" + talker + '\'');
        m2.j("MicroMsg.EcsConversationRecordStorage", "updateEcsUnhandledGiftCountAndRedLabelType, talker:" + talker + ", unhandled count:" + i16 + ", label type:" + i17 + ", last handle gift timestamp:" + j16 + ", ret:" + zExecSQL, null);
        return zExecSQL;
    }

    public final boolean O0(String talker, int i16) {
        o.g(talker, "talker");
        if (!R0(talker)) {
            f fVar = new f();
            fVar.field_talker = talker;
            fVar.field_ecsUnhandledGiftCount = i16;
            int i17 = uy.b.f376843a;
            fVar.field_ecsGiftRedLabelType = 0;
            boolean zInsert = insert(fVar);
            m2.j("MicroMsg.EcsConversationRecordStorage", "insertOrUpdateUnhandledCount, insert new, talker:" + talker + ", unhandled count:" + i16, null);
            return zInsert;
        }
        m2.j("MicroMsg.EcsConversationRecordStorage", "insertOrUpdateUnhandledCount, talker:" + talker + ", unhandled count:" + i16, null);
        boolean zExecSQL = execSQL("EcsConversationRecord", "UPDATE EcsConversationRecord SET ecsUnhandledGiftCount=" + i16 + " WHERE talker='" + talker + '\'');
        m2.j("MicroMsg.EcsConversationRecordStorage", "updateEcsUnhandledGiftCount, talker:" + talker + ", unhandled count:" + i16 + ", ret:" + zExecSQL, null);
        return zExecSQL;
    }

    public final boolean R0(String talker) {
        o.g(talker, "talker");
        f fVar = new f();
        fVar.field_talker = talker;
        boolean z16 = get(fVar, new String[0]);
        m2.j("MicroMsg.EcsConversationRecordStorage", "recordExist, talker:" + talker + ", is exist:" + z16, null);
        return z16;
    }

    public final f x0(String talker) {
        o.g(talker, "talker");
        f fVar = new f();
        fVar.field_talker = talker;
        if (get(fVar, new String[0])) {
            return fVar;
        }
        return null;
    }
}
