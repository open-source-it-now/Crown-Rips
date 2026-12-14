.class public abstract Lu5/g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field static final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    long-to-int v0, v0

    .line 6
    sput v0, Lu5/g;->a:I

    .line 7
    .line 8
    return-void
.end method

.method public static a()Lu5/e;
    .locals 1

    .line 1
    sget-object v0, Lu5/i;->b:Lu5/e;

    .line 2
    .line 3
    return-object v0
.end method
