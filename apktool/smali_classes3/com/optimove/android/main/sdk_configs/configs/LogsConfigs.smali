.class public Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private logsServiceEndpoint:Ljava/lang/String;

.field private prodLogsEnabled:Z

.field private tenantId:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;->tenantId:I

    .line 2
    .line 3
    return p0
.end method

.method public b()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;->prodLogsEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public c(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;->logsServiceEndpoint:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public d(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;->prodLogsEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public e(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;->tenantId:I

    .line 2
    .line 3
    return-void
.end method
