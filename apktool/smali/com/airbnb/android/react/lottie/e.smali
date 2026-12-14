.class public final synthetic Lcom/airbnb/android/react/lottie/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:LS0/j;


# direct methods
.method public synthetic constructor <init>(ZIILS0/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/airbnb/android/react/lottie/e;->a:Z

    .line 5
    .line 6
    iput p2, p0, Lcom/airbnb/android/react/lottie/e;->b:I

    .line 7
    .line 8
    iput p3, p0, Lcom/airbnb/android/react/lottie/e;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/airbnb/android/react/lottie/e;->d:LS0/j;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/airbnb/android/react/lottie/e;->a:Z

    .line 2
    .line 3
    iget v1, p0, Lcom/airbnb/android/react/lottie/e;->b:I

    .line 4
    .line 5
    iget v2, p0, Lcom/airbnb/android/react/lottie/e;->c:I

    .line 6
    .line 7
    iget-object p0, p0, Lcom/airbnb/android/react/lottie/e;->d:LS0/j;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p0}, Lcom/airbnb/android/react/lottie/g;->c(ZIILS0/j;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
