package yy0;

import android.database.Cursor;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b8;
import com.tencent.mm.storage.t6;
import com.tencent.mm.storage.u6;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import r53.i3;

/* loaded from: classes7.dex */
public class d implements de5.h {

    /* renamed from: i */
    public static final byte[] f440384i = new byte[0];

    /* renamed from: m */
    public static final q3 f440385m = new c(Looper.getMainLooper());

    /* renamed from: d */
    public List f440386d;

    /* renamed from: e */
    public List f440387e;

    /* renamed from: f */
    public List f440388f;

    /* renamed from: g */
    public List f440389g;

    /* renamed from: h */
    public k8 f440390h;

    public d(a aVar) {
    }

    public final List a(int i16, List list) throws NoSuchAlgorithmException {
        if (list == null) {
            m2.e("MicroMsg.AddrBookSyncHelper", "sync address book failed, null info list", null);
            return new LinkedList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String[] strArr = (String[]) it.next();
            if (strArr != null) {
                String str = strArr[0];
                String str2 = strArr[1];
                String str3 = strArr[2];
                String str4 = strArr[3];
                long jE1 = x8.E1(strArr[4]);
                if (str3 != null) {
                    if (!str3.equals("")) {
                        String strG = i16 == 1 ? rj.k.g(str3.getBytes()) : "";
                        if (i16 == 0) {
                            String strA = qo4.b.a(str3);
                            if (!x8.K0(strA)) {
                                strG = rj.k.g(strA.getBytes());
                            }
                        }
                        rz0.a aVar = new rz0.a();
                        aVar.f350850e = str2;
                        aVar.f350851f = k.b(str2);
                        aVar.f350852g = k.a(str2);
                        aVar.f350848c = str;
                        aVar.f350861p = str4;
                        aVar.f350847b = strG;
                        aVar.f350846a = rz0.a.d(strG);
                        aVar.N = jE1;
                        aVar.f350865t = aVar.a();
                        if (i16 == 1) {
                            aVar.f350859n = str3;
                        }
                        if (i16 == 0) {
                            aVar.f350858m = str3;
                        }
                        aVar.f350857l = i16;
                        aVar.O = 1095798;
                        arrayList.add(aVar);
                    }
                }
            }
        }
        return arrayList;
    }

    public final void b() {
        int i16;
        k8 k8Var = new k8("MicroMsg.AddrBookSyncHelper", "delete");
        ArrayList arrayList = new ArrayList();
        LinkedList linkedList = new LinkedList();
        Iterator it = this.f440387e.iterator();
        while (it.hasNext()) {
            linkedList.add(((String[]) it.next())[2]);
        }
        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
        Cursor cursorA = nz0.k.aa().f350877d.a("select addr_upload2.moblie , addr_upload2.md5 from addr_upload2 where addr_upload2.type = 0", null, 2);
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            i16 = 1;
            if (!cursorA.moveToNext()) {
                break;
            } else {
                arrayList2.add(new String[]{cursorA.getString(0), cursorA.getString(1)});
            }
        }
        cursorA.close();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            String[] strArr = (String[]) it5.next();
            String str = strArr[0];
            if (str == null) {
                str = "";
            }
            String str2 = strArr[1];
            if (str2 == null) {
                str2 = "";
            }
            if (!str.equals("") && !linkedList.contains(str)) {
                arrayList.add(str2);
            }
        }
        if (arrayList.size() > 0) {
            ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
            rz0.b bVarAa = nz0.k.aa();
            bVarAa.getClass();
            if (arrayList.size() > 0) {
                k8 k8Var2 = new k8("MicroMsg.AddrUploadStorage", "delete transaction");
                k8Var2.a("begin");
                long id6 = Thread.currentThread().getId();
                xu4.a0 a0Var = bVarAa.f350877d;
                long jB = a0Var.b(id6);
                try {
                    Iterator it6 = arrayList.iterator();
                    while (it6.hasNext()) {
                        String str3 = (String) it6.next();
                        if (str3 != null && str3.length() > 0) {
                            String[] strArr2 = new String[i16];
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append("");
                            Iterator it7 = it6;
                            sb6.append(rz0.a.d(str3));
                            strArr2[0] = sb6.toString();
                            if (a0Var.delete("addr_upload2", "id =?", strArr2) > 0) {
                                bVarAa.b(5, bVarAa, str3);
                            }
                            it6 = it7;
                            i16 = 1;
                        }
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.AddrUploadStorage", e16, "", new Object[0]);
                }
                a0Var.h(jB);
                k8Var2.a("end");
                k8Var2.b();
            }
            if (arrayList.size() != 0) {
                HashSet hashSet = new HashSet();
                Iterator it8 = ((ArrayList) ((u6) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ya()).O0(0)).iterator();
                while (it8.hasNext()) {
                    t6 t6Var = (t6) it8.next();
                    b8 b8VarP3 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().P3(t6Var.field_msgContent);
                    String str4 = b8VarP3.f183267i;
                    String str5 = b8VarP3.f183266h;
                    int i17 = b8VarP3.f183265g;
                    if (i17 == 10 || i17 == 11) {
                        if (arrayList.contains(str4) || arrayList.contains(str5)) {
                            hashSet.add(t6Var.field_talker);
                        }
                    }
                }
                hashSet.size();
                Iterator it9 = hashSet.iterator();
                while (it9.hasNext()) {
                    rz0.p0.c(0L, (String) it9.next());
                }
            }
        }
        k8Var.a("end");
        k8Var.b();
    }

    public final List c(List list, int i16, int i17) {
        LinkedList linkedList = new LinkedList();
        while (i16 < i17) {
            linkedList.add((rz0.a) list.get(i16));
            i16++;
        }
        return linkedList;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "AddrBookSyncHelper_addrBookRead";
    }

    @Override // java.lang.Runnable
    public void run() {
        List listC;
        List listC2;
        synchronized (f440384i) {
            HashSet hashSet = e.f440396a;
            r4.G().putInt("ADDRBOOK_HAD_UPDATE_KEY", 1);
            k8 k8Var = new k8("MicroMsg.AddrBookSyncHelper", "sync addrBook");
            this.f440390h = k8Var;
            k8Var.a("sync begin");
            this.f440386d = new LinkedList();
            m2.j("MicroMsg.AddrBookSyncHelper", "sync address book email size: " + this.f440386d.size(), null);
            this.f440389g = a(1, this.f440386d);
            this.f440387e = qo4.b.d(a3.f181960a);
            m2.j("MicroMsg.AddrBookSyncHelper", "sync address book mobile size: " + this.f440387e.size(), null);
            this.f440388f = a(0, this.f440387e);
            if (this.f440386d != null && this.f440389g.size() > 0) {
                int i16 = 0;
                while (i16 < this.f440389g.size()) {
                    m2.j("MicroMsg.AddrBookSyncHelper", "sync email index: " + i16, null);
                    int i17 = i16 + 100;
                    if (i17 < this.f440389g.size()) {
                        listC2 = c(this.f440389g, i16, i17);
                    } else {
                        List list = this.f440389g;
                        listC2 = c(list, i16, list.size());
                    }
                    m2.j("MicroMsg.AddrBookSyncHelper", "sync email listToSync size: " + listC2.size(), null);
                    rz0.p0.l(1, listC2);
                    i16 = i17;
                }
            }
            List list2 = this.f440388f;
            if (list2 != null && list2.size() != 0) {
                int i18 = 0;
                while (i18 < this.f440388f.size()) {
                    m2.j("MicroMsg.AddrBookSyncHelper", "sync mobile index: " + i18, null);
                    if (!rg0.j1.a()) {
                        m2.j("MicroMsg.AddrBookSyncHelper", "account not ready, stop sync", null);
                        q3 q3Var = f440385m;
                        Message messageObtainMessage = q3Var.obtainMessage();
                        messageObtainMessage.obj = Boolean.FALSE;
                        q3Var.sendMessage(messageObtainMessage);
                        return;
                    }
                    int i19 = i18 + 100;
                    if (i19 < this.f440388f.size()) {
                        listC = c(this.f440388f, i18, i19);
                    } else {
                        List list3 = this.f440388f;
                        listC = c(list3, i18, list3.size());
                    }
                    m2.j("MicroMsg.AddrBookSyncHelper", "sync mobile listToSync size: " + listC.size(), null);
                    rz0.p0.l(0, listC);
                    i18 = i19;
                }
                m2.j("MicroMsg.AddrBookSyncHelper", "sync ok", null);
                if (!rg0.j1.a()) {
                    m2.j("MicroMsg.AddrBookSyncHelper", "account not ready, exit", null);
                    q3 q3Var2 = f440385m;
                    Message messageObtainMessage2 = q3Var2.obtainMessage();
                    messageObtainMessage2.obj = Boolean.FALSE;
                    q3Var2.sendMessage(messageObtainMessage2);
                    return;
                }
                b();
                System.currentTimeMillis();
                this.f440390h.a("sync ok");
                this.f440390h.b();
                q3 q3Var3 = f440385m;
                Message messageObtainMessage3 = q3Var3.obtainMessage();
                messageObtainMessage3.obj = Boolean.TRUE;
                q3Var3.sendMessage(messageObtainMessage3);
                return;
            }
            m2.j("MicroMsg.AddrBookSyncHelper", "mobile list null stop service", null);
            q3 q3Var4 = f440385m;
            Message messageObtainMessage4 = q3Var4.obtainMessage();
            messageObtainMessage4.obj = Boolean.FALSE;
            q3Var4.sendMessage(messageObtainMessage4);
        }
    }
}
