.class public final synthetic Lcom/optimove/android/main/sdk_configs/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;

.field public final synthetic b:Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;

.field public final synthetic c:Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;


# direct methods
.method public synthetic constructor <init>(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/optimove/android/main/sdk_configs/f;->a:Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/optimove/android/main/sdk_configs/f;->b:Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/optimove/android/main/sdk_configs/f;->c:Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/main/sdk_configs/f;->a:Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/optimove/android/main/sdk_configs/f;->b:Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/f;->c:Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->b(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
