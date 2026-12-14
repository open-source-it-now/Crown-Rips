.class public final synthetic Lcom/optimove/android/main/sdk_configs/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Le6/a$e;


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
    iput-object p1, p0, Lcom/optimove/android/main/sdk_configs/c;->a:Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/optimove/android/main/sdk_configs/c;->b:Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/optimove/android/main/sdk_configs/c;->c:Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/main/sdk_configs/c;->a:Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/optimove/android/main/sdk_configs/c;->b:Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/c;->c:Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;

    .line 6
    .line 7
    check-cast p1, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;

    .line 8
    .line 9
    invoke-static {v0, v1, p0, p1}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->g(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
