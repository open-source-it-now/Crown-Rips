.class public abstract Lokio/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field private static final a:Lokio/b;

.field private static final b:Lokio/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lokio/b;->a:Lokio/b;

    .line 2
    .line 3
    sput-object v0, Lokio/c;->a:Lokio/b;

    .line 4
    .line 5
    sget-object v0, Lokio/d;->a:Lokio/d;

    .line 6
    .line 7
    sput-object v0, Lokio/c;->b:Lokio/d;

    .line 8
    .line 9
    return-void
.end method

.method public static final a()Lokio/b;
    .locals 1

    .line 1
    sget-object v0, Lokio/c;->a:Lokio/b;

    .line 2
    .line 3
    return-object v0
.end method
