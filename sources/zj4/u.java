package zj4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.HashSet;
import java.util.Iterator;
import ph5.p1;

/* loaded from: classes6.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f445348a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f445349b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashSet f445350c;

    static {
        u uVar = new u();
        HashSet hashSetB = p1.b("com.tencent.mtt", "com.tencent.mtt.x86", "com.tencent.mtt.qbx", "com.tencent.qbx5", "com.ucmobile", "com.ucmobile.lite", "com.android.chrome", "com.baidu.browser.apps", "com.baidu.searchbox", "com.baidu.searchbox.lite", "com.ijinshan.browser_fast", "com.qihoo.browser", "com.qihoo.contents", "org.mozilla.firefox", "sogou.mobile.explorer");
        f445348a = hashSetB;
        HashSet hashSet = new HashSet();
        f445350c = hashSet;
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_webview_browser_allow_list_1, "", true);
        kotlin.jvm.internal.o.d(strFa);
        uVar.a(strFa);
        String strFa2 = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_webview_browser_allow_list_2, "", true);
        kotlin.jvm.internal.o.d(strFa2);
        uVar.a(strFa2);
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_webview_browser_enable_block, 0) == 1;
        f445349b = z16;
        String strFa3 = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_webview_browser_block_list_1, "", true);
        kotlin.jvm.internal.o.d(strFa3);
        uVar.b(strFa3);
        String strFa4 = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_webview_browser_block_list_2, "", true);
        kotlin.jvm.internal.o.d(strFa4);
        uVar.b(strFa4);
        m2.j("MicroMsg.BrowserConfigManager", "initBrowserConfig allowBrowserList size: " + hashSetB.size() + ", " + hashSetB + ", enableBlockBrowser: " + z16 + ", blockBrowserList size: " + hashSet.size() + ", " + hashSet, null);
    }

    public final void a(String str) {
        Iterator it = wk5.n0.b0(str, new String[]{";"}, false, 0, 6, null).iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase();
            kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
            if (lowerCase.length() > 0) {
                HashSet hashSet = f445348a;
                if (!hashSet.contains(lowerCase)) {
                    hashSet.add(lowerCase);
                }
            }
        }
    }

    public final void b(String str) {
        Iterator it = wk5.n0.b0(str, new String[]{";"}, false, 0, 6, null).iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase();
            kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
            if (lowerCase.length() > 0) {
                HashSet hashSet = f445350c;
                if (!hashSet.contains(lowerCase)) {
                    hashSet.add(lowerCase);
                }
            }
        }
    }
}
