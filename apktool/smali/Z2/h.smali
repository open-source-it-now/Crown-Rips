.class public LZ2/h;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LZ2/d;


# instance fields
.field private final a:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LZ2/h;->a:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public createImageTranscoder(LD2/c;Z)LZ2/c;
    .locals 0

    .line 1
    new-instance p1, LZ2/g;

    .line 2
    .line 3
    iget p0, p0, LZ2/h;->a:I

    .line 4
    .line 5
    invoke-direct {p1, p2, p0}, LZ2/g;-><init>(ZI)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method
