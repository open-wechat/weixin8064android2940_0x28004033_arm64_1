package zt4;

import ah0.v;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sensitive.business.BusinessStackRecorder;
import java.util.LinkedList;
import java.util.ListIterator;
import kotlin.jvm.internal.o;
import ph5.n0;
import wk5.i0;
import yt4.g0;

/* loaded from: classes8.dex */
public final class e implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public static final e f447415d = new e();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        g0 g0Var;
        g0 g0Var2;
        int iNextIndex;
        g0 g0Var3;
        o.g(msg, "msg");
        LinkedList linkedList = BusinessStackRecorder.f182702i;
        synchronized (linkedList) {
            if (!(msg.obj instanceof c)) {
                msg = null;
            }
            if (msg != null) {
                Object obj = msg.obj;
                o.e(obj, "null cannot be cast to non-null type com.tencent.mm.sensitive.business.BusinessStackRecorder.MsgData");
                c cVar = (c) obj;
                String str = cVar.f447407a;
                b bVar = BusinessStackRecorder.f182699f;
                if (o.b(str, "com.tencent.mm.sensitive.SENSITIVE_PAGE_ENTER")) {
                    LinkedList linkedList2 = linkedList.contains(cVar) ^ true ? linkedList : null;
                    if (linkedList2 != null) {
                        linkedList2.add(cVar);
                    }
                    String str2 = cVar.f447412f;
                    if (!(str2.length() > 0)) {
                        str2 = null;
                    }
                    if (str2 == null) {
                        str2 = (String) BusinessStackRecorder.f182700g.get(cVar.f447408b);
                    }
                    if (str2 != null) {
                        try {
                            g0[] g0VarArrValues = g0.values();
                            int length = g0VarArrValues.length;
                            while (i < length) {
                                g0Var3 = g0VarArrValues[i];
                                if (i0.n(g0Var3.f439616d, str2, true)) {
                                    break;
                                }
                                i++;
                            }
                        } catch (IllegalArgumentException unused) {
                        }
                        g0Var3 = null;
                        if (g0Var3 != null) {
                            cVar.f447413g = g0Var3;
                            m2.j("BusinessStackRecorder", "enter business:" + g0Var3, null);
                            BusinessStackRecorder.f182703m.add(cVar);
                            b.a(bVar);
                        }
                    }
                } else if (o.b(str, "com.tencent.mm.sensitive.SENSITIVE_PAGE_RESUME")) {
                    LinkedList linkedList3 = linkedList.contains(cVar) ^ true ? linkedList : null;
                    if (linkedList3 != null) {
                        linkedList3.add(cVar);
                    }
                    String str3 = cVar.f447412f;
                    if (!(str3.length() > 0)) {
                        str3 = null;
                    }
                    if (str3 == null) {
                        str3 = (String) BusinessStackRecorder.f182700g.get(cVar.f447408b);
                    }
                    if (str3 != null) {
                        try {
                            g0[] g0VarArrValues2 = g0.values();
                            int length2 = g0VarArrValues2.length;
                            for (int i16 = 0; i16 < length2; i16++) {
                                g0Var2 = g0VarArrValues2[i16];
                                if (i0.n(g0Var2.f439616d, str3, true)) {
                                    break;
                                }
                            }
                        } catch (IllegalArgumentException unused2) {
                        }
                        g0Var2 = null;
                        if (g0Var2 != null) {
                            cVar.f447413g = g0Var2;
                            m2.j("BusinessStackRecorder", "resume business:" + g0Var2, null);
                            LinkedList linkedList4 = BusinessStackRecorder.f182703m;
                            if (o.b(n0.i0(linkedList4), cVar)) {
                                ListIterator listIterator = linkedList4.listIterator(linkedList4.size());
                                while (true) {
                                    if (!listIterator.hasPrevious()) {
                                        iNextIndex = -1;
                                        break;
                                    }
                                    if (o.b(((c) listIterator.previous()).f447408b, cVar.f447408b)) {
                                        iNextIndex = listIterator.nextIndex();
                                        break;
                                    }
                                }
                                Integer numValueOf = Integer.valueOf(iNextIndex);
                                if ((numValueOf.intValue() != -1 ? 1 : 0) == 0) {
                                    numValueOf = null;
                                }
                                if (numValueOf != null) {
                                    int iIntValue = numValueOf.intValue();
                                    b bVar2 = BusinessStackRecorder.f182699f;
                                    m2.j("BusinessStackRecorder", "already exist\uff0cmove to Top", null);
                                    LinkedList linkedList5 = BusinessStackRecorder.f182703m;
                                    linkedList5.remove(iIntValue);
                                    linkedList5.add(cVar);
                                } else {
                                    b bVar3 = BusinessStackRecorder.f182699f;
                                    m2.j("BusinessStackRecorder", "resume not exist\uff0cdo nothing", null);
                                }
                            } else {
                                linkedList4.add(cVar);
                                b.a(bVar);
                            }
                        }
                    }
                } else if (o.b(str, "com.tencent.mm.sensitive.SENSITIVE_PAGE_EXIT")) {
                    linkedList.remove(cVar);
                    String str4 = cVar.f447412f;
                    if (!(str4.length() > 0)) {
                        str4 = null;
                    }
                    if (str4 == null) {
                        str4 = (String) BusinessStackRecorder.f182700g.get(cVar.f447408b);
                    }
                    if (str4 != null) {
                        try {
                            g0[] g0VarArrValues3 = g0.values();
                            int length3 = g0VarArrValues3.length;
                            while (i < length3) {
                                g0Var = g0VarArrValues3[i];
                                if (i0.n(g0Var.f439616d, str4, true)) {
                                    break;
                                }
                                i++;
                            }
                        } catch (IllegalArgumentException unused3) {
                        }
                        g0Var = null;
                        if (g0Var != null) {
                            m2.j("BusinessStackRecorder", "exit business:" + g0Var, null);
                            v.c0(BusinessStackRecorder.f182703m, new d(cVar));
                            b.a(bVar);
                        }
                    }
                } else {
                    m2.j("BusinessStackRecorder", "handle illegal msg, do nothing", null);
                }
            }
        }
        return true;
    }
}
