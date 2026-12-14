.class public final synthetic LX5/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LX5/c;

.field public final synthetic b:Lcom/optimove/android/main/sdk_configs/configs/Configs;


# direct methods
.method public synthetic constructor <init>(LX5/c;Lcom/optimove/android/main/sdk_configs/configs/Configs;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX5/b;->a:LX5/c;

    .line 5
    .line 6
    iput-object p2, p0, LX5/b;->b:Lcom/optimove/android/main/sdk_configs/configs/Configs;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LX5/b;->a:LX5/c;

    .line 2
    .line 3
    iget-object p0, p0, LX5/b;->b:Lcom/optimove/android/main/sdk_configs/configs/Configs;

    .line 4
    .line 5
    invoke-static {v0, p0}, LX5/c;->a(LX5/c;Lcom/optimove/android/main/sdk_configs/configs/Configs;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
