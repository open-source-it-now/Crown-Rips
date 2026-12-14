.class Le0/f$c;
.super Le0/f$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le0/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "c"
.end annotation


# instance fields
.field private final a:Le0/f$a;


# direct methods
.method constructor <init>(Landroid/widget/TextView;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Le0/f$b;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Le0/f$a;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Le0/f$a;-><init>(Landroid/widget/TextView;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Le0/f$c;->a:Le0/f$a;

    .line 10
    .line 11
    return-void
.end method

.method private f()Z
    .locals 0

    .line 1
    invoke-static {}, Landroidx/emoji2/text/e;->i()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    xor-int/lit8 p0, p0, 0x1

    .line 6
    .line 7
    return p0
.end method


# virtual methods
.method a([Landroid/text/InputFilter;)[Landroid/text/InputFilter;
    .locals 1

    .line 1
    invoke-direct {p0}, Le0/f$c;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object p0, p0, Le0/f$c;->a:Le0/f$a;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Le0/f$a;->a([Landroid/text/InputFilter;)[Landroid/text/InputFilter;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Le0/f$c;->a:Le0/f$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Le0/f$a;->b()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method c(Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Le0/f$c;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p0, p0, Le0/f$c;->a:Le0/f$a;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Le0/f$a;->c(Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method d(Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Le0/f$c;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Le0/f$c;->a:Le0/f$a;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Le0/f$a;->i(Z)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p0, p0, Le0/f$c;->a:Le0/f$a;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Le0/f$a;->d(Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method e(Landroid/text/method/TransformationMethod;)Landroid/text/method/TransformationMethod;
    .locals 1

    .line 1
    invoke-direct {p0}, Le0/f$c;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object p0, p0, Le0/f$c;->a:Le0/f$a;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Le0/f$a;->e(Landroid/text/method/TransformationMethod;)Landroid/text/method/TransformationMethod;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method
