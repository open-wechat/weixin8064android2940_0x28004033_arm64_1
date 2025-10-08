package zc3;

import android.os.Message;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.z;
import iw1.d0;
import iw1.e0;
import java.util.UUID;
import oy1.e;
import vc5.i;

/* loaded from: classes11.dex */
public class b extends q3 {

    /* renamed from: a */
    public final /* synthetic */ c f443541a;

    public b(c cVar) {
        this.f443541a = cVar;
    }

    public final void b(int i16, long j16, boolean z16) {
        m2.j("MicroMsg.FLST", "handle msg %d ", 1);
        c cVar = this.f443541a;
        if (z16) {
            long j17 = cVar.f443543a;
            if (j17 != 0 && j17 == j16) {
                return;
            } else {
                cVar.f443543a = j16;
            }
        } else if (cVar.f443543a != j16) {
            return;
        }
        if (!gp.b.l(a3.f181960a, false)) {
            cVar.getClass();
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            messageObtain.obj = Long.valueOf(j16);
            cVar.f443544b.sendMessageAtFrontOfQueue(messageObtain);
            return;
        }
        String str = "FinderLive_" + j16 + "_" + UUID.randomUUID().toString();
        String str2 = z.f182616a;
        int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_finderlive_sensor_max_sampling_count, 0);
        if (iSa <= 0) {
            iSa = 0;
        }
        bd3.b bVar = new bd3.b(str, iSa);
        if (iSa > 0) {
            i iVar = ad3.c.f2530d;
            Object objA = iVar.f380944a;
            if (objA == null) {
                synchronized (iVar) {
                    objA = iVar.f380944a;
                    if (objA == null) {
                        objA = iVar.a();
                        iVar.f380944a = objA;
                    }
                }
            }
            ad3.c cVar2 = (ad3.c) objA;
            cVar2.c(1, i16, bVar, 0L);
            cVar2.c(3, 0, str, bVar.f14528b);
            int iSa2 = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_finderlive_sensor_report_interval, 0);
            int i17 = bVar.f14528b;
            if (iSa2 <= i17) {
                iSa2 = i17;
            }
            if (iSa2 > 0) {
                c cVar3 = this.f443541a;
                cVar3.getClass();
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 1;
                messageObtain2.arg1 = i16;
                messageObtain2.arg2 = 0;
                messageObtain2.obj = Long.valueOf(j16);
                cVar3.f443544b.sendMessageDelayed(messageObtain2, iSa2);
            }
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        try {
            int i16 = message.what;
            boolean z16 = true;
            if (i16 == 1) {
                int i17 = message.arg1;
                long jLongValue = ((Long) message.obj).longValue();
                if (message.arg2 <= 0) {
                    z16 = false;
                }
                b(i17, jLongValue, z16);
            } else if (i16 == 2) {
                ((Long) message.obj).longValue();
                m2.j("MicroMsg.FLST", "handle msg %d ", 1);
                c cVar = this.f443541a;
                cVar.f443544b.removeMessages(1);
                cVar.f443543a = 0L;
            }
        } catch (Throwable th6) {
            m2.j("MicroMsg.FLST", "handle msg %d error: %s", Integer.valueOf(message.what), th6.toString());
        }
    }
}
