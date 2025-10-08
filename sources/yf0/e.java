package yf0;

import android.text.TextUtils;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.tensorflow.lite.Tensor;

/* loaded from: classes11.dex */
public abstract class e implements of0.b {
    private static final int ONE_ARG = 1;
    private static final String TAG = "FeatureGroup";
    private String _uid;
    private Object extra;
    private boolean hasBuild = false;

    public final JSONObject a(String str, JSONObject jSONObject) throws IllegalAccessException, JSONException, SecurityException, IllegalArgumentException {
        String name = str.equals(getName()) ? getName() : str + "_" + getName();
        try {
            for (Field field : getClass().getFields()) {
                Object obj = field.get(this);
                if (obj != null && field.isAnnotationPresent(of0.a.class)) {
                    if (obj instanceof e) {
                        ((e) obj).a(name, jSONObject);
                    } else if (obj.getClass().isArray()) {
                        JSONArray jSONArray = new JSONArray();
                        for (int i16 = 0; i16 < Array.getLength(obj); i16++) {
                            jSONArray.put(d(Array.get(obj, i16)));
                        }
                        jSONObject.put(name + "_" + field.getName(), jSONArray);
                    } else {
                        jSONObject.put(name + "_" + field.getName(), d(obj));
                    }
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public Object b() {
        return this.extra;
    }

    @Override // of0.b
    public void build() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        try {
            for (Field field : getClass().getFields()) {
                Object obj = field.get(this);
                if ((obj instanceof e) && field.isAnnotationPresent(of0.a.class)) {
                    ((e) obj).build();
                }
            }
            this.hasBuild = true;
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
        }
    }

    public String c() {
        return this._uid;
    }

    public final Object d(Object obj) {
        if (!(obj instanceof Float)) {
            return obj;
        }
        int iFloatToIntBits = Float.floatToIntBits(((Float) obj).floatValue());
        byte[] bArr = new byte[4];
        for (int i16 = 0; i16 < 4; i16++) {
            bArr[i16] = (byte) (iFloatToIntBits >> (i16 * 8));
        }
        return Base64.encodeToString(bArr, 2);
    }

    public final void e(String str, Map map) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        try {
            String name = getName();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(TextUtils.isEmpty(name) ? "" : name + "_");
            String string = sb6.toString();
            for (Field field : getClass().getFields()) {
                Object obj = field.get(this);
                if (obj != null && field.isAnnotationPresent(of0.a.class)) {
                    if (obj instanceof e) {
                        ((e) obj).e(string, map);
                    } else {
                        map.put(string + field.getName(), obj);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public void f(Object obj) {
        this.extra = obj;
    }

    public void g(String str) {
        this._uid = str;
    }

    public String h() throws IllegalAccessException, JSONException, SecurityException, IllegalArgumentException {
        String name = getName();
        JSONObject jSONObject = new JSONObject();
        a(name, jSONObject);
        return jSONObject.toString();
    }

    public Object[] i(Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        if (obj == null || !(obj instanceof org.tensorflow.lite.d)) {
            return null;
        }
        org.tensorflow.lite.d dVar = (org.tensorflow.lite.d) obj;
        if (!this.hasBuild) {
            build();
        }
        int iC = dVar.c();
        HashMap map = new HashMap();
        e("", map);
        Object[] objArr = new Object[iC];
        for (int i16 = 0; i16 < iC; i16++) {
            Tensor tensorB = dVar.b(i16);
            if (!tensorB.f321664b.name().contains("FLOAT")) {
                return null;
            }
            int i17 = tensorB.i();
            Object obj2 = map.get(tensorB.h());
            boolean z16 = obj2 != null;
            if (obj2 != null) {
                boolean zIsArray = obj2.getClass().isArray();
                z16 = z16 && ((i17 == 1 && !zIsArray) || (i17 > 1 && zIsArray && i17 == Array.getLength(obj2)));
            }
            if (z16) {
                if (tensorB.i() == 1) {
                    objArr[i16] = new float[][]{new float[]{Float.valueOf(String.valueOf(obj2)).floatValue()}};
                } else {
                    float[][] fArr = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 1, i17);
                    if (obj2 instanceof int[]) {
                        int[] iArr = (int[]) obj2;
                        int length = iArr.length;
                        float[] fArr2 = new float[length];
                        for (int i18 = 0; i18 < length; i18++) {
                            fArr2[i18] = Float.valueOf(String.valueOf(iArr[i18])).floatValue();
                        }
                        fArr[0] = fArr2;
                    } else {
                        fArr[0] = (float[]) obj2;
                    }
                    objArr[i16] = fArr;
                }
            } else if (tensorB.i() == 1) {
                objArr[i16] = new float[][]{new float[]{0.0f}};
            } else {
                objArr[i16] = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 1, i17);
            }
        }
        return objArr;
    }
}
