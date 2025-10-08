package yv1;

import android.os.Message;
import android.os.RemoteException;
import com.tencent.mm.plugin.exdevice.jni.Java2CExDevice;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class b extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f439881a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(i iVar, String str) {
        super(str);
        this.f439881a = iVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        switch (message.what) {
            case 1:
                d dVar = (d) message.obj;
                ((a2) this.f439881a.f439912e).i6(1, 0, null, dVar.f439888a, dVar.f439889b, dVar.f439890c, dVar.f439891d);
                return;
            case 2:
                ((a2) this.f439881a.f439912e).i6(2, 0, null, null, null, 0, null);
                return;
            case 3:
                f fVar = (f) message.obj;
                ((a2) this.f439881a.f439912e).g(fVar.f439898a, fVar.f439899b, fVar.f439900c, fVar.f439901d);
                return;
            case 4:
                e eVar = (e) message.obj;
                ((a2) this.f439881a.f439912e).e(eVar.f439892a, eVar.f439893b, eVar.f439894c, eVar.f439895d);
                return;
            case 5:
                c cVar = (c) message.obj;
                x xVar = this.f439881a.f439912e;
                int i16 = message.arg1;
                long j16 = cVar.f439884a;
                short s16 = cVar.f439885b;
                short s17 = cVar.f439886c;
                byte[] bArr = cVar.f439887d;
                a2 a2Var = (a2) xVar;
                a2Var.getClass();
                Object[] objArr = new Object[5];
                objArr[0] = Integer.valueOf(i16);
                objArr[1] = Long.valueOf(j16);
                objArr[2] = Short.valueOf(s16);
                objArr[3] = Short.valueOf(s17);
                objArr[4] = Integer.valueOf(bArr != null ? bArr.length : 0);
                m2.j("MicroMsg.exdevice.RemoteBTDeviceAdapter", "onDeviceRequest errorCode = %d, deviceId = %d, seq = %d, cmdId = %d, data length = %d", objArr);
                p1 p1Var = new p1(null);
                p1Var.f439954c = s17;
                p1Var.f439955d = bArr;
                p1Var.f439952a = j16;
                p1Var.f439953b = s16;
                p1Var.f439956e = i16;
                q3 q3Var = a2Var.f439874p;
                if (q3Var.sendMessage(q3Var.obtainMessage(6, p1Var))) {
                    return;
                }
                m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mHandler.sendMessage failed!!!, message what = %d", 6);
                return;
            case 6:
            case 7:
            default:
                return;
            case 8:
                h hVar = (h) message.obj;
                i iVar = this.f439881a;
                long j17 = hVar.f439904a;
                w0 w0Var = hVar.f439905b;
                x xVar2 = iVar.f439912e;
                m2.j("MicroMsg.exdevice.BTDeviceManager", "startTaskImp, taskId = %d", Long.valueOf(j17));
                nh5.a.d(null, w0Var);
                try {
                    long deviceId = w0Var.getReqObj().getDeviceId();
                    if (!zv1.a.c("conneted_device", deviceId)) {
                        m2.s("MicroMsg.exdevice.BTDeviceManager", "Cannot startTask because this channel is close aready!!!", null);
                        f fVar2 = new f();
                        fVar2.f439898a = j17;
                        fVar2.f439900c = -1;
                        fVar2.f439899b = -1;
                        fVar2.f439901d = "Channel is close aready!!!";
                        q3 q3Var2 = i.f439910h.f439913f;
                        nh5.a.g(null, q3Var2.sendMessage(q3Var2.obtainMessage(3, 0, 0, fVar2)));
                        return;
                    }
                    HashMap map = iVar.f439911d;
                    if (!map.containsKey(Long.valueOf(deviceId))) {
                        m2.e("MicroMsg.exdevice.BTDeviceManager", "Cannot find Channel by DeviceInfo(%s) in mMapDeviceChannelId", Long.valueOf(deviceId));
                        ((a2) xVar2).g(j17, -1, -1, "Cannot find Channel by DeviceInfo!!!");
                        return;
                    }
                    Java2CExDevice.AccessoryCmd accessoryCmd = new Java2CExDevice.AccessoryCmd();
                    accessoryCmd.channelID = ((Long) map.get(Long.valueOf(deviceId))).longValue();
                    try {
                        accessoryCmd.reqCmdID = w0Var.getReqObj().de();
                        accessoryCmd.respCmdID = w0Var.getReqObj().s4();
                        try {
                            byte[] bArrB8 = w0Var.getReqObj().B8();
                            int iS5 = w0Var.getReqObj().s5();
                            if (Java2CExDevice.startTaskV2(j17, (short) iS5, accessoryCmd, bArrB8) != 0) {
                                m2.e("MicroMsg.exdevice.BTDeviceManager", "Java2CExDevice.startTaskV2 Failed!!!", null);
                                return;
                            } else {
                                m2.j("MicroMsg.exdevice.BTDeviceManager", "------let task go------ taskId = %d, deviceId = %d, channelId = %d, seq = %d, reqCmdId = %d, respCmdId = %d", Long.valueOf(j17), Long.valueOf(deviceId), Long.valueOf(accessoryCmd.channelID), Integer.valueOf(iS5), Integer.valueOf(accessoryCmd.reqCmdID), Integer.valueOf(accessoryCmd.respCmdID));
                                return;
                            }
                        } catch (RemoteException e16) {
                            m2.e("MicroMsg.exdevice.BTDeviceManager", "Remote getDataOut failed!!! %s", e16.getMessage());
                            m2.n("MicroMsg.exdevice.BTDeviceManager", e16, "", new Object[0]);
                            ((a2) xVar2).g(j17, -1, -1, "Remote getDataOut failed!!!!!!");
                            return;
                        }
                    } catch (RemoteException e17) {
                        m2.e("MicroMsg.exdevice.BTDeviceManager", "Remote getResquestCmdId or getResponseCmdId failed!!! %s", e17.getMessage());
                        m2.n("MicroMsg.exdevice.BTDeviceManager", e17, "", new Object[0]);
                        ((a2) xVar2).g(j17, -1, -1, "Remote getResquestCmdId or getResponseCmdId failed!!!");
                        return;
                    }
                } catch (RemoteException e18) {
                    m2.e("MicroMsg.exdevice.BTDeviceManager", "Remote getDeviceId failed!!! %s", e18.getMessage());
                    m2.n("MicroMsg.exdevice.BTDeviceManager", e18, "", new Object[0]);
                    ((a2) xVar2).g(j17, -1, -1, "Remote getDeviceId failed!!!");
                    return;
                }
            case 9:
                i iVar2 = this.f439881a;
                long jLongValue = ((Long) message.obj).longValue();
                iVar2.getClass();
                m2.j("MicroMsg.exdevice.BTDeviceManager", "stopTaskImp taskId = %d", Long.valueOf(jLongValue));
                Java2CExDevice.stopTaskV2(jLongValue);
                return;
            case 10:
                g gVar = (g) message.obj;
                i iVar3 = this.f439881a;
                long j18 = gVar.f439902a;
                byte[] bArr2 = gVar.f439903b;
                iVar3.getClass();
                m2.j("MicroMsg.exdevice.BTDeviceManager", "------setChannelSessionKeyImp------ deviceId = %d", Long.valueOf(j18));
                HashMap map2 = iVar3.f439911d;
                if (map2.containsKey(Long.valueOf(j18))) {
                    Java2CExDevice.setChannelSessionKeyV2(((Long) map2.get(Long.valueOf(j18))).longValue(), bArr2);
                    return;
                } else {
                    m2.e("MicroMsg.exdevice.BTDeviceManager", "Cannot find deviceId in the map", null);
                    return;
                }
            case 11:
                synchronized (this.f439881a.f439914g) {
                    i.d(this.f439881a, ((Long) message.obj).longValue());
                }
                return;
            case 12:
                synchronized (this.f439881a.f439914g) {
                    this.f439881a.f(((Long) message.obj).longValue());
                }
                return;
        }
    }
}
