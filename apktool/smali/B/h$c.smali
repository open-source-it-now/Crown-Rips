.class public final LB/h$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LB/h$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LB/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private final a:[LB/h$d;


# direct methods
.method public constructor <init>([LB/h$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB/h$c;->a:[LB/h$d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()[LB/h$d;
    .locals 0

    .line 1
    iget-object p0, p0, LB/h$c;->a:[LB/h$d;

    .line 2
    .line 3
    return-object p0
.end method
