package zv4;

import android.os.Bundle;
import bv4.n0;
import com.tencent.ilink.network.ResourceRequestScene;
import com.tencent.mm.jni.utils.UtilsJni;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.udr.c0;
import com.tencent.mm.udr.v0;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import ph5.b0;
import ph5.p0;
import rd5.t0;
import wq4.cd6;
import wq4.dd6;
import wq4.hd6;
import wq4.nd6;
import wq4.pd6;
import wq4.xc6;

/* loaded from: classes8.dex */
public class t {

    /* renamed from: a */
    public static t f447748a;

    /* JADX WARN: Removed duplicated region for block: B:136:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0104 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(zv4.t r23, java.lang.String r24, java.util.List r25, int r26, int r27, long r28, java.lang.String r30, com.tencent.mm.udr.api.UDRConstants$UDRResourceScene r31, java.util.Map r32, wv4.i r33) throws java.lang.ClassNotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 743
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zv4.t.a(zv4.t, java.lang.String, java.util.List, int, int, long, java.lang.String, com.tencent.mm.udr.api.UDRConstants$UDRResourceScene, java.util.Map, wv4.i):void");
    }

    public static void b(t tVar, String str, int i16) {
        tVar.getClass();
        r4 r4VarDa = ((v0) ((c0) n0.c(c0.class))).da("UDRSyncSTORAGE");
        if (r4VarDa == null) {
            m2.e("MicroMsg.UDRLogic", "set block time fail mmkv is nil", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i16 > 0) {
            r4VarDa.putInt("UDRBlockTime" + str, i16);
        }
        r4VarDa.putLong("UDRLastProjectCheckTime" + str, jCurrentTimeMillis);
        m2.j("MicroMsg.UDRLogic", "set projectId:%s,block:%d,currentTime:%d", str, Integer.valueOf(i16), Long.valueOf(jCurrentTimeMillis));
    }

    public static t g() {
        if (f447748a == null) {
            synchronized (t.class) {
                f447748a = new t();
            }
        }
        return f447748a;
    }

    public void c(List list, Map map, int i16, Map map2, wv4.i iVar) {
        m2.j("MicroMsg.UDRLogic", "batch check", null);
        boolean zL0 = x8.L0(list);
        z zVar = z.f447768a;
        if (zL0) {
            m2.e("MicroMsg.UDRLogic", "batch check projectIdList is nil", null);
            zVar.a(1000, 0, null, null, 0, UDRConstants$UDRResourceScene.BatchCheck, iVar);
            throw null;
        }
        HashMap map3 = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (l(str)) {
                List list2 = map != null ? (List) map.get(str) : null;
                Map map4 = map2 != null ? (Map) map2.get(str) : null;
                HashMap map5 = new HashMap();
                if (x8.L0(list2)) {
                    List listJ = j(str);
                    if (listJ != null) {
                        Iterator it5 = ((ArrayList) listJ).iterator();
                        while (it5.hasNext()) {
                            WxUdrResource wxUdrResource = (WxUdrResource) it5.next();
                            if (wxUdrResource != null) {
                                map5.put(wxUdrResource.getName(), Integer.valueOf(wxUdrResource.version));
                                m2.j("MicroMsg.UDRLogic", "batch check %s,version:%d", wxUdrResource.getName(), Integer.valueOf(wxUdrResource.version));
                            }
                        }
                    }
                    map3.put(str, new y20.o(str, null, map5, map4, i16));
                } else {
                    Iterator it6 = list2.iterator();
                    while (it6.hasNext()) {
                        WxUdrResource wxUdrResourceH = h(str, (String) it6.next());
                        if (wxUdrResourceH != null) {
                            map5.put(wxUdrResourceH.getName(), Integer.valueOf(wxUdrResourceH.version));
                            m2.j("MicroMsg.UDRLogic", "batch check with name %s,version:%d", wxUdrResourceH.getName(), Integer.valueOf(wxUdrResourceH.version));
                        }
                    }
                    map3.put(str, new y20.o(str, list2, map5, map4, i16));
                }
            } else {
                m2.j("MicroMsg.UDRLogic", "pre check projectId fail:%s", str);
            }
        }
        if (map3.size() == 0) {
            m2.j("MicroMsg.UDRLogic", "batch check items size is 0", null);
            Iterator it7 = list.iterator();
            while (it7.hasNext()) {
                zVar.a(1003, 0, (String) it7.next(), null, 0, UDRConstants$UDRResourceScene.BatchCheck, iVar);
            }
            return;
        }
        y20.r rVar = (y20.r) n0.c(y20.r.class);
        p pVar = new p(this, map3, iVar);
        my2.v vVar = (my2.v) rVar;
        vVar.getClass();
        if (a3.q()) {
            vVar.sa();
            vVar.ya();
            m2.j("MicroMsg.ILinkFeatureService", "start to batchCheck udr resources : " + map3, null);
            xc6 xc6Var = new xc6();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map3.entrySet()) {
                String str2 = ((y20.o) entry.getValue()).f428773a;
                arrayList.add(str2);
                dd6 dd6Var = new dd6();
                dd6Var.f397292d = str2;
                List list3 = ((y20.o) entry.getValue()).f428774b;
                if (list3 != null) {
                    Iterator it8 = list3.iterator();
                    while (it8.hasNext()) {
                        dd6Var.f397293e.add((String) it8.next());
                    }
                }
                Map map6 = ((y20.o) entry.getValue()).f428775c;
                LinkedList local_resources = dd6Var.f397294f;
                kotlin.jvm.internal.o.f(local_resources, "local_resources");
                vVar.Ka(map6, local_resources);
                Map map7 = ((y20.o) entry.getValue()).f428776d;
                LinkedList project_parameters = dd6Var.f397295g;
                kotlin.jvm.internal.o.f(project_parameters, "project_parameters");
                vVar.Ma(map7, project_parameters);
                dd6Var.f397296h = ((y20.o) entry.getValue()).f428777e;
                xc6Var.f414210d.add(dd6Var);
            }
            LinkedList app_parameters = xc6Var.f414211e;
            kotlin.jvm.internal.o.f(app_parameters, "app_parameters");
            vVar.Ia(app_parameters);
            vVar.ma(com.google.protobuf.y.g(xc6Var.toByteArray()), ResourceRequestScene.kBatch, new my2.r(arrayList, vVar.f307767f, System.currentTimeMillis(), null), pVar);
        }
    }

    public void d(String str, List list, int i16, Map map, wv4.i iVar) throws ClassNotFoundException, IOException {
        y20.o oVar;
        m2.j("MicroMsg.UDRLogic", "check %s", str);
        boolean zK0 = x8.K0(str);
        z zVar = z.f447768a;
        if (zK0) {
            m2.e("MicroMsg.UDRLogic", "check projectId is nil", null);
            zVar.a(1000, 0, str, null, 0, UDRConstants$UDRResourceScene.Check, iVar);
            return;
        }
        if (!l(str)) {
            m2.j("MicroMsg.UDRLogic", "pre check projectId fail:%s", str);
            zVar.a(1003, 0, str, null, 0, UDRConstants$UDRResourceScene.Check, iVar);
            return;
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        if (x8.L0(list)) {
            List listJ = j(str);
            if (listJ != null) {
                Iterator it = ((ArrayList) listJ).iterator();
                while (it.hasNext()) {
                    WxUdrResource wxUdrResource = (WxUdrResource) it.next();
                    if (wxUdrResource != null) {
                        map3.put(wxUdrResource.getName(), Integer.valueOf(wxUdrResource.version));
                        m2.j("MicroMsg.UDRLogic", "check %s,version:%d", wxUdrResource.getName(), Integer.valueOf(wxUdrResource.version));
                    }
                }
            }
            oVar = new y20.o(str, null, map3, map, i16);
        } else {
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                WxUdrResource wxUdrResourceH = h(str, (String) it5.next());
                if (wxUdrResourceH != null) {
                    map3.put(wxUdrResourceH.getName(), Integer.valueOf(wxUdrResourceH.version));
                    m2.j("MicroMsg.UDRLogic", "check with name %s,version:%d", wxUdrResourceH.getName(), Integer.valueOf(wxUdrResourceH.version));
                }
            }
            oVar = new y20.o(str, list, map3, map, i16);
        }
        map2.put(str, oVar);
        y20.r rVar = (y20.r) n0.c(y20.r.class);
        o oVar2 = new o(this, map2, iVar);
        my2.v vVar = (my2.v) rVar;
        vVar.getClass();
        if (a3.q()) {
            vVar.sa();
            vVar.ya();
            m2.j("MicroMsg.ILinkFeatureService", "start to check udr resources : " + oVar, null);
            cd6 cd6Var = new cd6();
            String str2 = oVar.f428773a;
            cd6Var.f396339d = str2;
            List list2 = oVar.f428774b;
            if (list2 != null) {
                Iterator it6 = list2.iterator();
                while (it6.hasNext()) {
                    cd6Var.f396340e.add((String) it6.next());
                }
            }
            LinkedList local_resources = cd6Var.f396341f;
            kotlin.jvm.internal.o.f(local_resources, "local_resources");
            vVar.Ka(oVar.f428775c, local_resources);
            LinkedList project_parameters = cd6Var.f396342g;
            kotlin.jvm.internal.o.f(project_parameters, "project_parameters");
            vVar.Ma(oVar.f428776d, project_parameters);
            cd6Var.f396343h = oVar.f428777e;
            LinkedList app_parameters = cd6Var.f396344i;
            kotlin.jvm.internal.o.f(app_parameters, "app_parameters");
            vVar.Ia(app_parameters);
            vVar.ma(com.google.protobuf.y.g(cd6Var.toByteArray()), ResourceRequestScene.kNormal, new my2.r(b0.c(str2), vVar.f307766e, System.currentTimeMillis(), null), oVar2);
        }
    }

    public final void e(String str, String str2, int i16, int i17, int i18, int i19, long j16, UDRConstants$UDRResourceScene uDRConstants$UDRResourceScene, wv4.i iVar, float f16) {
        z.f447768a.a(i18, i19, str, str2, i16, uDRConstants$UDRResourceScene, iVar);
        aw4.b bVar = aw4.b.f10191a;
        bVar.c(str, str2, i16, i17, uDRConstants$UDRResourceScene, 0, i18, i19, 0L, f16);
        bVar.c(str, str2, i16, i17, uDRConstants$UDRResourceScene, 2, i18, i19, j16, f16);
    }

    public List f() {
        Bundle bundleA;
        try {
            bundleA = cw4.d.a("getAllResource", null, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.UDRLogic", e16, "", new Object[0]);
            bundleA = null;
        }
        if (bundleA == null) {
            m2.j("MicroMsg.UDRLogic", "getAllResource bundle is null", null);
            return null;
        }
        bundleA.setClassLoader(WxUdrResource.class.getClassLoader());
        if (bundleA.containsKey("UdrAllResource")) {
            return bundleA.getParcelableArrayList("UdrAllResource");
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    public WxUdrResource h(String str, String str2) throws ClassNotFoundException, IOException {
        Bundle bundleA;
        String str3 = str + "#" + str2;
        try {
            bundleA = cw4.d.a("getResource", str3, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.UDRLogic", e16, "", new Object[0]);
            bundleA = null;
        }
        if (bundleA == null) {
            m2.j("MicroMsg.UDRLogic", "getResource %s bundle is null", str3);
            return null;
        }
        bundleA.setClassLoader(WxUdrResource.class.getClassLoader());
        WxUdrResource wxUdrResource = (WxUdrResource) bundleA.getParcelable("UdrResource");
        if (!u.e(wxUdrResource)) {
            m(wxUdrResource);
            m2.j("MicroMsg.UDRLogic", "projectId:%s,name:%s,file not exist", wxUdrResource.g(), wxUdrResource.getName());
            return null;
        }
        m2.j("MicroMsg.UDRLogic", "getResource projectId:%s,name:%s,version:%d", wxUdrResource.g(), wxUdrResource.getName(), Integer.valueOf(wxUdrResource.version));
        byte[] byteArray = wxUdrResource.extInfo;
        if (byteArray != null) {
            kotlin.jvm.internal.o.g(byteArray, "byteArray");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray);
            int iAvailable = byteArrayInputStream.available();
            p0 p0Var = p0.f327427d;
            if (iAvailable != 0) {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    Object object = objectInputStream.readObject();
                    kotlin.jvm.internal.o.e(object, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.String>>");
                    p0Var = (List) object;
                } catch (EOFException unused) {
                }
                objectInputStream.close();
            }
            wxUdrResource.f184896y = p0Var;
        }
        return wxUdrResource;
    }

    public byte[] i(String str, String str2) throws Throwable {
        Bundle bundleA;
        String str3 = str + "#" + str2;
        try {
            bundleA = cw4.d.a("getResource", str3, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.UDRLogic", e16, "", new Object[0]);
            bundleA = null;
        }
        if (bundleA == null) {
            m2.j("MicroMsg.UDRLogic", "getResourceDecrypt %s bundle is null", str3);
            return null;
        }
        bundleA.setClassLoader(WxUdrResource.class.getClassLoader());
        WxUdrResource wxUdrResource = (WxUdrResource) bundleA.getParcelable("UdrResource");
        if (!u.e(wxUdrResource)) {
            m(wxUdrResource);
            m2.j("MicroMsg.UDRLogic", "projectId:%s,name:%s,file not exist", wxUdrResource.g(), wxUdrResource.getName());
            return null;
        }
        m2.j("MicroMsg.UDRLogic", "getResourceDecrypt projectId:%s,name:%s,version:%d", wxUdrResource.g(), wxUdrResource.getName(), Integer.valueOf(wxUdrResource.version));
        byte[] bArrO = w6.O(wxUdrResource.getPath(), 0, (int) w6.l(wxUdrResource.getPath()));
        if (bArrO == null) {
            m2.j("MicroMsg.UDRLogic", "projectId:%s,name:%s,read file buffer fail", wxUdrResource.g(), wxUdrResource.getName());
            return null;
        }
        byte[] bArrAesGcmDecryptWithNonce = UtilsJni.AesGcmDecryptWithNonce(wxUdrResource.G, wxUdrResource.H, wxUdrResource.f184877J, wxUdrResource.I, bArrO);
        if (bArrAesGcmDecryptWithNonce != null) {
            return bArrAesGcmDecryptWithNonce;
        }
        m2.j("MicroMsg.UDRLogic", "projectId:%s,name:%s,decrypt file buffer fail", wxUdrResource.g(), wxUdrResource.getName());
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    public List j(String str) {
        Bundle bundleA;
        try {
            bundleA = cw4.d.a("getResourceList", str, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.UDRLogic", e16, "", new Object[0]);
            bundleA = null;
        }
        if (bundleA == null) {
            m2.j("MicroMsg.UDRLogic", "getResourceList %s bundle is null", str);
            return null;
        }
        bundleA.setClassLoader(WxUdrResource.class.getClassLoader());
        if (bundleA.containsKey("UdrResourceList")) {
            ArrayList<WxUdrResource> parcelableArrayList = bundleA.getParcelableArrayList("UdrResourceList");
            ArrayList arrayList = new ArrayList();
            if (!x8.L0(parcelableArrayList)) {
                for (WxUdrResource wxUdrResource : parcelableArrayList) {
                    if (u.e(wxUdrResource)) {
                        byte[] byteArray = wxUdrResource.extInfo;
                        if (byteArray != null) {
                            try {
                                kotlin.jvm.internal.o.g(byteArray, "byteArray");
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray);
                                int iAvailable = byteArrayInputStream.available();
                                p0 p0Var = p0.f327427d;
                                if (iAvailable != 0) {
                                    ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                                    try {
                                        Object object = objectInputStream.readObject();
                                        kotlin.jvm.internal.o.e(object, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.String>>");
                                        p0Var = (List) object;
                                    } catch (EOFException unused) {
                                    }
                                    objectInputStream.close();
                                }
                                wxUdrResource.f184896y = p0Var;
                            } catch (Exception e17) {
                                m2.e("MicroMsg.UDRLogic", "getResourceList Ext projectId:%s", str);
                                m2.n("MicroMsg.UDRLogic", e17, "UDR deserialize Exception", new Object[0]);
                            }
                        }
                        arrayList.add(wxUdrResource);
                    } else {
                        m(wxUdrResource);
                        m2.j("MicroMsg.UDRLogic", "getResourceList projectId:%s,name:%s,file not exist", wxUdrResource.g(), wxUdrResource.getName());
                    }
                }
                return arrayList;
            }
        }
        return null;
    }

    public void k(List list, HashMap map, com.tencent.mm.protobuf.g gVar) {
        m2.j("MicroMsg.UDRLogic", "period check offset:%s", gVar);
        if (x8.L0(list)) {
            m2.e("MicroMsg.UDRLogic", "period check projectIdList is nil", null);
            return;
        }
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            m2.j("MicroMsg.UDRLogic", "period check %s", str);
            Map map3 = map != null ? (Map) map.get(str) : null;
            HashMap map4 = new HashMap();
            List listJ = j(str);
            if (listJ != null) {
                Iterator it5 = ((ArrayList) listJ).iterator();
                while (it5.hasNext()) {
                    WxUdrResource wxUdrResource = (WxUdrResource) it5.next();
                    if (wxUdrResource != null) {
                        map4.put(wxUdrResource.getName(), Integer.valueOf(wxUdrResource.version));
                        m2.j("MicroMsg.UDRLogic", "period check name:%s,version:%d", wxUdrResource.getName(), Integer.valueOf(wxUdrResource.version));
                    }
                }
            }
            map2.put(str, new y20.o(str, null, map4, map3, 0));
        }
        y20.r rVar = (y20.r) n0.c(y20.r.class);
        q qVar = new q(this, map2, list, map);
        my2.v vVar = (my2.v) rVar;
        vVar.getClass();
        if (a3.q()) {
            vVar.sa();
            vVar.ya();
            m2.j("MicroMsg.ILinkFeatureService", "start to periodCheck udr resources : " + map2, null);
            nd6 nd6Var = new nd6();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map2.entrySet()) {
                String str2 = ((y20.o) entry.getValue()).f428773a;
                arrayList.add(str2);
                pd6 pd6Var = new pd6();
                pd6Var.f407302d = str2;
                Map map5 = ((y20.o) entry.getValue()).f428775c;
                LinkedList local_resources = pd6Var.f407303e;
                kotlin.jvm.internal.o.f(local_resources, "local_resources");
                vVar.Ka(map5, local_resources);
                Map map6 = ((y20.o) entry.getValue()).f428776d;
                LinkedList project_parameters = pd6Var.f407304f;
                kotlin.jvm.internal.o.f(project_parameters, "project_parameters");
                vVar.Ma(map6, project_parameters);
                nd6Var.f405602d.add(pd6Var);
            }
            LinkedList app_parameters = nd6Var.f405603e;
            kotlin.jvm.internal.o.f(app_parameters, "app_parameters");
            vVar.Ia(app_parameters);
            if (gVar != null) {
                nd6Var.f405604f = gVar;
            }
            vVar.ma(com.google.protobuf.y.g(nd6Var.toByteArray()), ResourceRequestScene.kPeriod, new my2.r(arrayList, vVar.f307768g, System.currentTimeMillis(), null), qVar);
        }
        ((t0) t0.f344539d).h(new x(list), "UDRUtil#Period");
    }

    public final boolean l(String str) {
        r4 r4VarDa = ((v0) ((c0) n0.c(c0.class))).da("UDRSyncSTORAGE");
        if (r4VarDa == null) {
            m2.e("MicroMsg.UDRLogic", "pre check block get storage fail,storage is nil", null);
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = r4VarDa.getLong("UDRLastProjectCheckTime" + str, 0L);
        long j17 = r4VarDa.getLong("UDRBlockTime" + str, 0L);
        if (j16 == 0 || j17 == 0) {
            m2.j("MicroMsg.UDRLogic", "pre check success projectId:%s,currentTime %d lastCheck %d block %d", str, Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Long.valueOf(j17));
            return true;
        }
        long j18 = jCurrentTimeMillis - j16;
        if (j18 > j17) {
            m2.j("MicroMsg.UDRLogic", "It's time to check resource. projectId:%s,duration:%d,block:%d,lastCheckTime:%d,currentTime:%d", str, Long.valueOf(j18), Long.valueOf(j17), Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis));
            return true;
        }
        m2.j("MicroMsg.UDRLogic", "It's not time to check resource. projectId:%s,duration:%d,block:%d", str, Long.valueOf(j18), Long.valueOf(j17));
        return false;
    }

    public void m(WxUdrResource wxUdrResource) {
        if (wxUdrResource == null) {
            m2.e("MicroMsg.UDRLogic", "remove db fail,info is nil", null);
            return;
        }
        w6.h(wxUdrResource.getPath());
        w6.f(wxUdrResource.postPath);
        try {
            cw4.d.a("removeResource", wxUdrResource.f(), null);
        } catch (Exception e16) {
            m2.n("MicroMsg.UDRLogic", e16, "", new Object[0]);
        }
    }

    public void n(String projectId, String name, int i16, String str) throws ClassNotFoundException, IOException {
        y20.o oVar;
        r rVar = new r(this);
        m2.j("MicroMsg.UDRLogic", "specified check:%s,name:%s,version:%d,extInfo:%s", projectId, name, Integer.valueOf(i16), str);
        if (x8.K0(projectId)) {
            m2.e("MicroMsg.UDRLogic", "specified check projectId is nil", null);
            rVar.a(1000, 0, projectId, null, 0);
            return;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (x8.K0(name)) {
            List listJ = j(projectId);
            if (listJ != null) {
                Iterator it = ((ArrayList) listJ).iterator();
                while (it.hasNext()) {
                    WxUdrResource wxUdrResource = (WxUdrResource) it.next();
                    if (wxUdrResource != null) {
                        map2.put(wxUdrResource.getName(), Integer.valueOf(wxUdrResource.version));
                        m2.j("MicroMsg.UDRLogic", "check %s,version:%d", wxUdrResource.getName(), Integer.valueOf(wxUdrResource.version));
                    }
                }
            }
            oVar = new y20.o(projectId, null, map2, null, 0);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(name);
            WxUdrResource wxUdrResourceH = h(projectId, name);
            if (wxUdrResourceH != null) {
                map2.put(wxUdrResourceH.getName(), Integer.valueOf(wxUdrResourceH.version));
                m2.j("MicroMsg.UDRLogic", "check with name %s,version:%d", wxUdrResourceH.getName(), Integer.valueOf(wxUdrResourceH.version));
            }
            oVar = new y20.o(projectId, arrayList, map2, null, 0);
        }
        map.put(projectId, oVar);
        y20.r rVar2 = (y20.r) n0.c(y20.r.class);
        s sVar = new s(this, map, rVar);
        my2.v vVar = (my2.v) rVar2;
        vVar.getClass();
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        if (a3.q()) {
            vVar.sa();
            vVar.ya();
            m2.j("MicroMsg.ILinkFeatureService", "start to check udr resources : ".concat(projectId), null);
            hd6 hd6Var = new hd6();
            hd6Var.f400742d = projectId;
            hd6Var.f400743e = name;
            hd6Var.f400744f = i16;
            vVar.ma(com.google.protobuf.y.g(hd6Var.toByteArray()), ResourceRequestScene.kSpecified, new my2.r(b0.c(projectId), vVar.f307769h, System.currentTimeMillis(), str), sVar);
        }
    }

    public void o(WxUdrResource wxUdrResource) {
        if (wxUdrResource == null) {
            m2.e("MicroMsg.UDRLogic", "resource is empty.", null);
            return;
        }
        if (x8.K0(wxUdrResource.getPath())) {
            m2.e("MicroMsg.UDRLogic", "resource path is empty.", null);
            return;
        }
        z7 z7VarA = z7.a(wxUdrResource.getPath());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            m2.e("MicroMsg.UDRLogic", "resource file isn't exist.", null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("UdrResource", wxUdrResource);
        try {
            cw4.d.a("insertResource", wxUdrResource.f(), bundle);
        } catch (Exception e16) {
            m2.n("MicroMsg.UDRLogic", e16, "", new Object[0]);
        }
    }
}
