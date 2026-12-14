.class public final synthetic Lcom/reactnativegooglesignin/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/google/android/gms/tasks/OnCompleteListener;


# instance fields
.field public final synthetic a:Lcom/reactnativegooglesignin/RNGoogleSigninModule;


# direct methods
.method public synthetic constructor <init>(Lcom/reactnativegooglesignin/RNGoogleSigninModule;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/reactnativegooglesignin/f;->a:Lcom/reactnativegooglesignin/RNGoogleSigninModule;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onComplete(Lcom/google/android/gms/tasks/Task;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/reactnativegooglesignin/f;->a:Lcom/reactnativegooglesignin/RNGoogleSigninModule;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->c(Lcom/reactnativegooglesignin/RNGoogleSigninModule;Lcom/google/android/gms/tasks/Task;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
