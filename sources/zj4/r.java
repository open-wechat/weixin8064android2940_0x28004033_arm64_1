package zj4;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import bs.y;
import com.tencent.mm.plugin.webview.ui.tools.browser.BrowserChooseUI;
import com.tencent.mm.pluginsdk.model.g3;
import com.tencent.mm.pluginsdk.model.k3;
import com.tencent.mm.pluginsdk.model.l3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import eo.g0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import wk5.i0;
import wk5.n0;

/* loaded from: classes6.dex */
public final class r {

    /* renamed from: a */
    public static k3 f445346a;

    public static final Intent a(Context context, Intent intent, String str, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        Bundle bundle = new Bundle();
        bundle.putString("target_url", str);
        bundle.putParcelable("target_intent", intent);
        if (intent != null) {
            intent.putExtra("targeturl", str);
        }
        if (intent != null) {
            intent.putExtra("show_browser_setting_entry", z16);
        }
        Intent intent2 = new Intent();
        intent2.setClass(context, BrowserChooseUI.class);
        intent2.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 4);
        intent2.putExtra("targetintent", intent);
        intent2.putExtra("transferback", bundle);
        return intent2;
    }

    public static final String b(Context context, ResolveInfo resolveInfo) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(context, "context");
        if (resolveInfo == null) {
            return "";
        }
        CharSequence charSequenceLoadLabel = resolveInfo.activityInfo.loadLabel(context.getPackageManager());
        if (charSequenceLoadLabel == null || (string = charSequenceLoadLabel.toString()) == null) {
            string = "";
        }
        Matcher matcher = Pattern.compile("\\(.*\u63a8\u8350.*\\)", 2).matcher(string);
        if (!matcher.find()) {
            return n0.q0(string).toString();
        }
        String strReplaceAll = matcher.replaceAll("");
        return (strReplaceAll == null || (string2 = n0.q0(strReplaceAll).toString()) == null) ? "" : string2;
    }

    public static final List c(Context context, Intent intent) {
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        ApplicationInfo applicationInfo;
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            return new ArrayList();
        }
        intent.addCategory("android.intent.category.BROWSABLE");
        Uri data = intent.getData();
        String string = data != null ? data.toString() : null;
        if (!(string == null || string.length() == 0) && (i0.x(string, "https://view.inews.qq.com", false, 2, null) || i0.w(string, "http://view.inews.qq.com", false))) {
            Intent intent2 = new Intent(intent);
            intent2.setData(Uri.parse("https://mp.weixin.qq.com"));
            intent = intent2;
        }
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager != null ? packageManager.queryIntentActivities(intent, 131072) : null;
        if (listQueryIntentActivities == null) {
            listQueryIntentActivities = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            if (resolveInfo != null) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if ((((activityInfo == null || (applicationInfo = activityInfo.applicationInfo) == null) ? 0 : applicationInfo.flags) & 1) > 0) {
                    Object[] objArr = new Object[1];
                    objArr[0] = activityInfo != null ? activityInfo.packageName : null;
                    m2.j("MicroMsg.BrowserChooseDialogHelper", "filterBrowserList package: %s is system application", objArr);
                    arrayList3.add(resolveInfo);
                } else {
                    HashSet hashSet = u.f445348a;
                    String str = activityInfo != null ? activityInfo.packageName : null;
                    HashSet hashSet2 = u.f445348a;
                    if (str != null) {
                        lowerCase = str.toLowerCase();
                        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                    } else {
                        lowerCase = null;
                    }
                    if (ph5.n0.M(hashSet2, lowerCase)) {
                        ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                        String str2 = activityInfo2 != null ? activityInfo2.packageName : null;
                        if (f445346a == null) {
                            ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).getClass();
                            f445346a = l3.a().b(0, null);
                        }
                        k3 k3Var = f445346a;
                        kotlin.jvm.internal.o.d(k3Var);
                        if (str2 != null) {
                            lowerCase2 = str2.toLowerCase();
                            kotlin.jvm.internal.o.f(lowerCase2, "toLowerCase(...)");
                        } else {
                            lowerCase2 = null;
                        }
                        if (k3Var.h(lowerCase2)) {
                            arrayList4.add(resolveInfo);
                        } else {
                            arrayList2.add(resolveInfo);
                        }
                    } else {
                        if (u.f445349b) {
                            ActivityInfo activityInfo3 = resolveInfo.activityInfo;
                            String str3 = activityInfo3 != null ? activityInfo3.packageName : null;
                            HashSet hashSet3 = u.f445350c;
                            if (str3 != null) {
                                lowerCase3 = str3.toLowerCase();
                                kotlin.jvm.internal.o.f(lowerCase3, "toLowerCase(...)");
                            } else {
                                lowerCase3 = null;
                            }
                            if (ph5.n0.M(hashSet3, lowerCase3)) {
                                Object[] objArr2 = new Object[1];
                                ActivityInfo activityInfo4 = resolveInfo.activityInfo;
                                objArr2[0] = activityInfo4 != null ? activityInfo4.packageName : null;
                                m2.j("MicroMsg.BrowserChooseDialogHelper", "filterBrowserList package: %s is in block list", objArr2);
                            }
                        }
                        arrayList.add(resolveInfo);
                    }
                }
            }
        }
        arrayList.addAll(0, arrayList3);
        arrayList.addAll(arrayList3.size(), arrayList4);
        arrayList.addAll(arrayList3.size() + arrayList4.size(), arrayList2);
        m2.j("MicroMsg.BrowserChooseDialogHelper", "filterBrowserList resolveList: %s, finalList: %s, systemBrowserCount: %d, qqBrowserList: %s, filteredAllowList: %s", Integer.valueOf(listQueryIntentActivities.size()), Integer.valueOf(arrayList.size()), Integer.valueOf(arrayList3.size()), Integer.valueOf(arrayList4.size()), Integer.valueOf(arrayList2.size()));
        return arrayList;
    }

    public static final Drawable d(Context context, ResolveInfo resolveInfo) throws PackageManager.NameNotFoundException {
        PackageManager packageManager;
        Drawable drawableH;
        kotlin.jvm.internal.o.g(context, "context");
        Drawable drawableH2 = null;
        if (resolveInfo == null || (packageManager = context.getPackageManager()) == null) {
            return null;
        }
        try {
            String str = resolveInfo.resolvePackageName;
            if (str != null && resolveInfo.icon != 0) {
                Resources resourcesForApplication = packageManager.getResourcesForApplication(str);
                kotlin.jvm.internal.o.f(resourcesForApplication, "getResourcesForApplication(...)");
                try {
                    drawableH = js4.i.h(resourcesForApplication, resolveInfo.icon);
                } catch (Resources.NotFoundException unused) {
                    drawableH = null;
                }
                if (drawableH != null) {
                    return drawableH;
                }
            }
            int iconResource = resolveInfo.getIconResource();
            if (iconResource != 0) {
                Resources resourcesForApplication2 = packageManager.getResourcesForApplication(resolveInfo.activityInfo.packageName);
                kotlin.jvm.internal.o.f(resourcesForApplication2, "getResourcesForApplication(...)");
                try {
                    drawableH2 = js4.i.h(resourcesForApplication2, iconResource);
                } catch (Resources.NotFoundException unused2) {
                }
                if (drawableH2 != null) {
                    return drawableH2;
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.BrowserChooseDialogHelper", "Couldn't find resources for package", e16);
        }
        return resolveInfo.loadIcon(packageManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(Context context, Intent intent, ResolveInfo resolveInfo) {
        String stringExtra;
        ActivityInfo activityInfo;
        ActivityInfo activityInfo2;
        Uri data;
        ActivityInfo activityInfo3;
        String str = null;
        if (intent != null) {
            try {
                stringExtra = intent.getStringExtra("targeturl");
            } catch (Exception e16) {
                m2.n("MicroMsg.BrowserChooseDialogHelper", e16, "onBrowserItemClick exception", new Object[0]);
                return;
            }
        } else {
            stringExtra = null;
        }
        Object[] objArr = new Object[3];
        objArr[0] = (resolveInfo == null || (activityInfo3 = resolveInfo.activityInfo) == null) ? null : activityInfo3.packageName;
        objArr[1] = (intent == null || (data = intent.getData()) == null) ? null : data.toString();
        objArr[2] = stringExtra;
        m2.j("MicroMsg.BrowserChooseDialogHelper", "openInBrowser package: %s, uri: %s, url: %s", objArr);
        ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).getClass();
        k3 k3VarB = l3.a().b(0, null);
        if (k3VarB.h((resolveInfo == null || (activityInfo2 = resolveInfo.activityInfo) == null) ? null : activityInfo2.packageName)) {
            ((g3) ((y) k3VarB)).s(context, stringExtra);
            return;
        }
        if (intent != null) {
            intent.addFlags(524288);
            if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null) {
                str = activityInfo.packageName;
            }
            if (str == null) {
                str = "";
            }
            intent.setPackage(str);
        } else {
            intent = null;
        }
        if (eo.h.c(29)) {
            PendingIntent activity = PendingIntent.getActivity(context, 0, intent, g0.a(134217728));
            if (activity != null) {
                activity.send(context, 1, null, q.f445345a, null);
                return;
            }
            return;
        }
        if (context != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/browser/BrowserChooseDialogHelper", "openInBrowser", "(Landroid/content/Context;Landroid/content/Intent;Landroid/content/pm/ResolveInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/browser/BrowserChooseDialogHelper", "openInBrowser", "(Landroid/content/Context;Landroid/content/Intent;Landroid/content/pm/ResolveInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
