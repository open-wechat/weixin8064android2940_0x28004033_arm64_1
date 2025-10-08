package yn;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.provider.Settings;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import eo.e0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import u3.j;

/* loaded from: classes8.dex */
public abstract class e {

    /* renamed from: a */
    public static Boolean f437905a;

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0088, code lost:
    
        if (r7 == false) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(android.content.Context r7, android.content.Intent r8, java.lang.String r9, android.net.Uri r10) {
        /*
            boolean r7 = android.text.TextUtils.isEmpty(r9)
            r8 = 0
            r10 = 0
            if (r7 != 0) goto L8b
            com.tencent.mm.vfs.z7 r7 = com.tencent.mm.vfs.z7.a(r9)
            java.lang.String r0 = r7.f199965f
            if (r0 == 0) goto L29
            java.lang.String r4 = com.tencent.mm.vfs.e8.k(r0, r10, r10)
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L29
            com.tencent.mm.vfs.z7 r0 = new com.tencent.mm.vfs.z7
            java.lang.String r2 = r7.f199963d
            java.lang.String r3 = r7.f199964e
            java.lang.String r5 = r7.f199966g
            java.lang.String r6 = r7.f199967h
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            r7 = r0
        L29:
            com.tencent.mm.vfs.b3 r0 = com.tencent.mm.vfs.a3.f199467a
            com.tencent.mm.vfs.z2 r7 = r0.o(r7, r8)
            boolean r0 = r7.a()
            if (r0 != 0) goto L37
            r7 = r10
            goto L3f
        L37:
            com.tencent.mm.vfs.q2 r0 = r7.f199952a
            java.lang.String r7 = r7.f199953b
            boolean r7 = r0.B(r7)
        L3f:
            if (r7 == 0) goto L8a
            com.tencent.mm.vfs.z7 r7 = com.tencent.mm.vfs.z7.a(r9)
            java.lang.String r0 = r7.f199965f
            if (r0 == 0) goto L62
            java.lang.String r4 = com.tencent.mm.vfs.e8.k(r0, r10, r10)
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L62
            com.tencent.mm.vfs.z7 r0 = new com.tencent.mm.vfs.z7
            java.lang.String r2 = r7.f199963d
            java.lang.String r3 = r7.f199964e
            java.lang.String r5 = r7.f199966g
            java.lang.String r6 = r7.f199967h
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            r7 = r0
        L62:
            com.tencent.mm.vfs.b3 r0 = com.tencent.mm.vfs.a3.f199467a
            com.tencent.mm.vfs.z2 r7 = r0.o(r7, r8)
            boolean r0 = r7.a()
            if (r0 != 0) goto L70
            r7 = r10
            goto L88
        L70:
            com.tencent.mm.vfs.q2 r0 = r7.f199952a
            java.lang.String r7 = r7.f199953b
            java.lang.String r1 = r0.z(r7, r10)
            if (r1 == 0) goto L84
            java.io.File r7 = new java.io.File
            r7.<init>(r1)
            boolean r7 = r7.canRead()
            goto L88
        L84:
            boolean r7 = r0.B(r7)
        L88:
            if (r7 != 0) goto L8b
        L8a:
            return r10
        L8b:
            r7 = 1
            if (r9 == 0) goto L9b
            java.io.InputStream r8 = com.tencent.mm.vfs.w6.F(r9)     // Catch: java.lang.Throwable -> L94 java.lang.Exception -> L98
            r10 = r7
            goto L9b
        L94:
            r7 = move-exception
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.f182599a
            throw r7
        L98:
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.f182599a
            goto L9e
        L9b:
            com.tencent.mm.sdk.platformtools.x8.v1(r8)
        L9e:
            if (r10 == 0) goto Lad
            qy1.d r8 = qy1.d.g()
            java.lang.String r9 = "clicfg_check_media_only_part_permission"
            int r8 = r8.i(r9, r7, r7, r7)
            if (r8 == r7) goto Lad
            return r7
        Lad:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: yn.e.a(android.content.Context, android.content.Intent, java.lang.String, android.net.Uri):boolean");
    }

    public static boolean b(Context context) {
        if (context == null) {
            context = a3.f181960a;
        }
        if (Build.VERSION.SDK_INT < 34 || context.getApplicationInfo().targetSdkVersion < 34) {
            return false;
        }
        if (e0.h()) {
            return j.a(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0 && j.a(context, "android.permission.READ_MEDIA_IMAGES") != 0;
        }
        if (j.a(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0) {
            return (j.a(context, "android.permission.READ_MEDIA_IMAGES") == 0 && j.a(context, "android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
        }
        return false;
    }

    public static boolean c(int i16) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method method;
        int iIntValue;
        if (i16 == 0) {
            return true;
        }
        Object systemService = a3.f181960a.getSystemService("appops");
        if (systemService != null) {
            try {
                Class<?> cls = Class.forName("android.app.AppOpsManager");
                Class<?> cls2 = Integer.TYPE;
                method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            } catch (ClassNotFoundException e16) {
                m2.e("MicroMsg.PermissionUtil", "ClassNotFoundException class:android.app.AppOpsManager! Error:%s", e16.getMessage());
            } catch (NoSuchMethodException e17) {
                m2.e("MicroMsg.PermissionUtil", "onVoiceRcdStartRequest meizu NoSuchMethodException method:checkOpNoThrow! Error:%s", e17.getMessage());
            }
        } else {
            method = null;
        }
        if (method != null) {
            try {
                iIntValue = ((Integer) method.invoke(systemService, Integer.valueOf(i16), Integer.valueOf(a3.f181960a.getApplicationInfo().uid), a3.f181961b)).intValue();
            } catch (Exception e18) {
                m2.e("MicroMsg.PermissionUtil", "invoke checkOpNoThrow Exception! Error:%s", e18.getMessage());
                iIntValue = -1;
            }
            if (iIntValue != 0) {
                m2.e("MicroMsg.PermissionUtil", "ret:%d showAlert to ask for record permission for wechat!", Integer.valueOf(iIntValue));
                return false;
            }
        }
        return true;
    }

    public static boolean d() {
        if (Build.MANUFACTURER.equalsIgnoreCase("meizu")) {
            return c(26);
        }
        return true;
    }

    public static boolean e(Context context) {
        if (f437905a == null) {
            if (context != null) {
                try {
                    context.getPackageManager().hasSystemFeature("org.chromium.arc.device_management");
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
        return f437905a.booleanValue();
    }

    public static boolean f(Context context) {
        try {
            boolean zBooleanValue = ((Boolean) Settings.class.getDeclaredMethod("canDrawOverlays", Context.class).invoke(null, context)).booleanValue();
            m2.j("MicroMsg.PermissionUtil", "isFloatWindowOpAllowed allowed: " + zBooleanValue, null);
            return zBooleanValue;
        } catch (Exception e16) {
            m2.e("MicroMsg.PermissionUtil", "getDeclaredMethod:canDrawOverlays! Error:%s, etype:%s", e16.getMessage(), e16.getClass().getCanonicalName());
            return true;
        }
    }

    public static void g(Context context) {
        if (Build.MANUFACTURER.equalsIgnoreCase("meizu")) {
            try {
                Intent intent = new Intent();
                intent.setClassName("com.android.settings", "com.android.settings.applications.AppsCheckReadPermission");
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/compatible/permission/PermissionUtil", "showPermissionSettingsOfMeizu", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/compatible/permission/PermissionUtil", "showPermissionSettingsOfMeizu", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (Exception unused) {
                m2.e("MicroMsg.PermissionUtil", "unable start activity AppsCheckReadPermission", null);
                try {
                    Intent intent2 = new Intent("android.settings.APP_OPS_SETTINGS");
                    intent2.addCategory("android.intent.category.DEFAULT");
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent2);
                    Collections.reverse(arrayList2);
                    ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/compatible/permission/PermissionUtil", "showPermissionSettingsOfMeizu", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(context, "com/tencent/mm/compatible/permission/PermissionUtil", "showPermissionSettingsOfMeizu", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } catch (Exception unused2) {
                    m2.e("MicroMsg.PermissionUtil", "unable start activity APP_OPS_SETTINGS", null);
                    try {
                        Intent intent3 = new Intent();
                        intent3.setClassName("com.android.settings", "com.android.settings.Settings$AppControlSettingsActivity");
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(intent3);
                        Collections.reverse(arrayList3);
                        ie0.a.d(context, arrayList3.toArray(), "com/tencent/mm/compatible/permission/PermissionUtil", "showPermissionSettingsOfMeizu", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        context.startActivity((Intent) arrayList3.get(0));
                        ie0.a.f(context, "com/tencent/mm/compatible/permission/PermissionUtil", "showPermissionSettingsOfMeizu", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    } catch (Exception unused3) {
                        m2.e("MicroMsg.PermissionUtil", "unable start activity AppControlSettingsActivity", null);
                    }
                }
            }
        }
    }
}
