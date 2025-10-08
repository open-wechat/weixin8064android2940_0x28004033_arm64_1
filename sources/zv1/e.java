package zv1;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.i0;
import ht4.l0;

/* loaded from: classes8.dex */
public class e extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f447618e = {l0.getCreateSQLs(d.D, "HardIotCdnInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f447619d;

    public e(i0 i0Var) {
        super(i0Var, d.D, "HardIotCdnInfo", null);
        this.f447619d = i0Var;
    }

    public boolean x0(long j16) {
        if (this.f447619d.delete("HardIotCdnInfo", "msgid=?", new String[]{String.valueOf(j16)}) <= 0) {
            m2.j("MicroMsg.exdevice.HardIotCdnInfoStorage", "delete HardIotCdnInfo fail, msgId = %d", Long.valueOf(j16));
            return false;
        }
        m2.j("MicroMsg.exdevice.HardIotCdnInfoStorage", "delete HardIotCdnInfo ok, msgId = %d", Long.valueOf(j16));
        return true;
    }
}
