package z50;

import android.os.Looper;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.MusicCheckErrorEvent;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.mv.ui.uic.l0;
import com.tencent.mm.plugin.mv.ui.uic.m0;
import com.tencent.mm.plugin.mv.ui.uic.n0;
import com.tencent.mm.plugin.mv.ui.uic.s1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import da3.o2;
import dl.hk;
import dl.ik;
import java.util.ArrayList;
import java.util.Iterator;
import rd5.t0;
import wq4.kc3;
import wq4.sy;
import wq4.vg4;

/* loaded from: classes9.dex */
public class h0 implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        ca3.j jVar;
        ca3.e eVarL = ca3.t.l();
        if (eVarL instanceof ca3.z) {
            ca3.z zVar = (ca3.z) eVarL;
            zVar.getClass();
            if (n1Var instanceof fa3.a) {
                m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "onSceneEnd errCode:%d", Integer.valueOf(i17));
                if (!(i16 == 4 && i17 == -24)) {
                    if (i16 == 0 && i17 == 0) {
                        o2.da().O0(((fa3.a) n1Var).f227629f.f410279d, false);
                        return;
                    }
                    return;
                }
                sy syVar = ((fa3.a) n1Var).f227629f;
                if (zVar.z() != null && syVar.f410279d.equals(zVar.z().field_musicId)) {
                    ((ca3.t) zVar.B()).o();
                }
                o2.da().O0(syVar.f410279d, true);
                m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "onSceneEnd music is block %s", zVar.z().field_musicId);
                MusicCheckErrorEvent musicCheckErrorEvent = new MusicCheckErrorEvent();
                hk hkVar = musicCheckErrorEvent.f51856g;
                hkVar.f213042a = i17;
                hkVar.f213043b = str;
                musicCheckErrorEvent.e();
                return;
            }
            if (n1Var instanceof fa3.b) {
                if (i16 == 0 && i17 == 0) {
                    fa3.b bVar = (fa3.b) n1Var;
                    kc3 kc3Var = bVar.f227632f;
                    String str2 = bVar.f227633g.field_musicId;
                    if (kc3Var == null || str2 == null) {
                        return;
                    }
                    Iterator it = ((ArrayList) zVar.f21339e).iterator();
                    while (it.hasNext()) {
                        String str3 = (String) it.next();
                        if (str3.equals(str2)) {
                            String strF = yy0.j1.f(kc3Var.f403032e);
                            String strF2 = yy0.j1.f(kc3Var.f403033f);
                            String strF3 = yy0.j1.f(kc3Var.f403031d);
                            ((t0) t0.f344539d).g(new ca3.v(zVar, str3, strF, strF2, strF3, bVar));
                            m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "get response %s %s %s", strF, strF2, strF3);
                            if (x8.K0(strF2)) {
                                return;
                            }
                            MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
                            ik ikVar = musicPlayerEvent.f51857g;
                            ikVar.f213155a = 6;
                            ikVar.f213157c = bVar.f227633g.field_musicId;
                            musicPlayerEvent.b(Looper.getMainLooper());
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (n1Var instanceof fa3.c) {
                m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "GetShakeMusicUrl onSceneEnd errType:%d, errCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
                fa3.c cVar = (fa3.c) n1Var;
                m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "getShakeMusicUrlScene callback, playUrl:%s, tempPlayUrl:%s", cVar.f227639g, cVar.f227638f);
                if (i16 == 0 && i17 == 0) {
                    String str4 = cVar.f227639g;
                    String str5 = cVar.f227638f;
                    u2 u2Var = ea3.d.f220030a;
                    if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5)) {
                        ea3.d.f220030a.put(str4, str5);
                        ea3.d.f220031b.put(str4, Long.valueOf(System.currentTimeMillis()));
                    }
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(558L, 214L, 1L, true);
                }
                ia3.a aVarZ = zVar.z();
                if (aVarZ != null && !TextUtils.isEmpty(aVarZ.f268920a2) && aVarZ.f268920a2.equalsIgnoreCase(cVar.f227639g)) {
                    m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "music playUrl is same, start to play shake music", null);
                    ((ca3.q) zVar.B()).d(aVarZ.D0());
                    return;
                } else {
                    if (aVarZ != null) {
                        m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "music playUrl is diff, don't play, current playUrl is %s, netscene playUrl is %s", aVarZ.f268920a2, cVar.f227639g);
                        return;
                    }
                    return;
                }
            }
            if (n1Var instanceof fa3.d) {
                m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "MusicLiveGetLink onSceneEnd errType:%d, errCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
                fa3.d dVar = (fa3.d) n1Var;
                if (i16 == 0 && i17 == 0) {
                    ea3.c.f220024a.a(dVar.K());
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(558L, 221L, 1L, true);
                }
                ia3.a aVarZ2 = zVar.z();
                ea3.c cVar2 = ea3.c.f220024a;
                String str6 = aVarZ2.field_mid;
                String str7 = str6 == null ? null : (String) ea3.c.f220025b.get(str6);
                if (str7 == null) {
                    m2.e("MicroMsg.Music.MusicWechatPrivateLogic", "why cacheUrl is null after get new url.", null);
                }
                String str8 = aVarZ2.f268920a2;
                String str9 = str7 != null ? str7 : str8;
                m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "change music url: old Url:%s, new url:%s", str8, str9);
                aVarZ2.f268920a2 = str9;
                if (dVar.K() != null && dVar.K().size() > 0) {
                    vg4 vg4Var = (vg4) dVar.K().get(0);
                    if (vg4Var == null) {
                        return;
                    }
                    String str10 = vg4Var.f412506m;
                    if (str10 != null && str10.length() > 0 && (jVar = zVar.f21343i) != null) {
                        String str11 = vg4Var.f412506m;
                        m0 m0Var = (m0) jVar;
                        m0Var.f142472a.f142495i.set(6, str11);
                        m0Var.f142472a.F3();
                        AppCompatActivity activity = m0Var.f142472a.getActivity();
                        kotlin.jvm.internal.o.g(activity, "activity");
                        s1 s1Var = (s1) d05.z.f207384a.a(activity).a(s1.class);
                        n0 n0Var = m0Var.f142472a;
                        s1Var.J3(n0Var.f142495i, n0Var.f142496m, false);
                        m2.j(m0Var.f142472a.f142491e, "get lyric from MidLink " + str11, null);
                        ((t0) t0.f344539d).g(new l0(m0Var.f142472a, str11));
                        ca3.z zVar2 = (ca3.z) ((ca3.k) m0Var.f142473b);
                        if (zVar2.f21343i != null) {
                            zVar2.f21343i = null;
                        }
                    }
                }
                ((ca3.q) zVar.B()).d(aVarZ2.D0());
                if (x8.K0(str9) || !str9.equals(str8)) {
                    m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "music playUrl is diff, don't play, current playUrl is %s, netscene playUrl is %s", aVarZ2.f268920a2, str7);
                } else {
                    m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "music playUrl is same, url:%s", aVarZ2.f268920a2);
                }
            }
        }
    }
}
