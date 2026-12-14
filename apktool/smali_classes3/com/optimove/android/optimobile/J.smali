.class public final synthetic Lcom/optimove/android/optimobile/J;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/google/android/gms/tasks/OnSuccessListener;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/optimove/android/optimobile/J;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/optimove/android/optimobile/J;->b:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onSuccess(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/J;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/optimove/android/optimobile/J;->b:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v0, p0, p1}, Lcom/optimove/android/optimobile/PushRegistration$UnregisterTask;->b(Ljava/lang/Object;Landroid/content/Context;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
