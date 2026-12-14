.class public final LO/a;
.super Landroid/text/style/ClickableSpan;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:I

.field private final b:LO/i;

.field private final c:I


# direct methods
.method public constructor <init>(ILO/i;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/text/style/ClickableSpan;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LO/a;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LO/a;->b:LO/i;

    .line 7
    .line 8
    iput p3, p0, LO/a;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance p1, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "ACCESSIBILITY_CLICKABLE_SPAN_ID"

    .line 7
    .line 8
    iget v1, p0, LO/a;->a:I

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LO/a;->b:LO/i;

    .line 14
    .line 15
    iget p0, p0, LO/a;->c:I

    .line 16
    .line 17
    invoke-virtual {v0, p0, p1}, LO/i;->h0(ILandroid/os/Bundle;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method
