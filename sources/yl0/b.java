package yl0;

import androidx.camera.core.CameraState;

/* loaded from: classes13.dex */
public abstract /* synthetic */ class b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f437537a;

    static {
        int[] iArr = new int[em0.f.values().length];
        try {
            iArr[0] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            em0.f fVar = em0.f.f222058d;
            iArr[1] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            em0.f fVar2 = em0.f.f222058d;
            iArr[2] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[CameraState.Type.values().length];
        try {
            iArr2[CameraState.Type.PENDING_OPEN.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[CameraState.Type.OPENING.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[CameraState.Type.OPEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[CameraState.Type.CLOSING.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[CameraState.Type.CLOSED.ordinal()] = 5;
        } catch (NoSuchFieldError unused8) {
        }
        f437537a = iArr2;
    }
}
