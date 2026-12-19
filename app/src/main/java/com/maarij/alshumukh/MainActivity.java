<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>شركة معارج الشموخ المتطورة | للمقاولات العامة والتشطيبات</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Amiri:wght@700&family=Tajawal:wght@300;400;500;700;800&display=swap" rel="stylesheet">
  <style>
    :root {
      --bg-dark: #0b0d10;
      --bg-surface: #12161c;
      --bg-card: #171c24;
      --bg-card-hover: #1e2530;
      --gold: #d4af37;
      --gold-light: #f0d575;
      --gold-soft: rgba(212, 175, 55, 0.14);
      --text-main: #f5f6f8;
      --text-muted: #a6b0bf;
      --border-subtle: rgba(255, 255, 255, 0.08);
      --border-gold: rgba(212, 175, 55, 0.35);
      --success: #22c55e;
      --radius-lg: 22px;
      --radius-md: 14px;
      --shadow-luxury: 0 24px 60px rgba(0, 0, 0, 0.55);
      --transition: all 0.32s cubic-bezier(0.22, 1, 0.36, 1);
    }

    * {
      box-sizing: border-box;
      margin: 0;
      padding: 0;
    }

    html {
      scroll-behavior: smooth;
    }

    body {
      font-family: 'Tajawal', sans-serif;
      background:
        radial-gradient(circle at 12% 8%, rgba(212, 175, 55, 0.11), transparent 36%),
        radial-gradient(circle at 88% 22%, rgba(74, 118, 168, 0.11), transparent 40%),
        var(--bg-dark);
      color: var(--text-main);
      line-height: 1.75;
      overflow-x: hidden;
    }

    .container {
      width: min(1220px, 92%);
      margin-inline: auto;
    }

    /* شريط التنقل */
    header {
      position: sticky;
      top: 0;
      z-index: 100;
      backdrop-filter: blur(16px);
      background: rgba(11, 13, 16, 0.82);
      border-bottom: 1px solid var(--border-subtle);
    }

    .nav-wrap {
      display: flex;
      align-items: center;
      justify-content: space-between;
      gap: 16px;
      padding: 14px 0;
    }

    .brand {
      display: flex;
      align-items: center;
      gap: 14px;
      text-decoration: none;
      color: inherit;
    }

    .brand-mark {
      width: 48px;
      height: 48px;
      border-radius: 14px;
      background: linear-gradient(135deg, var(--gold), #8c6a14);
      display: grid;
      place-items: center;
      color: #0b0d10;
      font-weight: 800;
      font-size: 1.2rem;
      box-shadow: 0 8px 24px rgba(212, 175, 55, 0.28);
      flex-shrink: 0;
    }

    .brand-text strong {
      display: block;
      font-size: 1.05rem;
      font-weight: 800;
      letter-spacing: -0.2px;
    }

    .brand-text span {
      display: block;
      font-size: 0.78rem;
      color: var(--gold-light);
    }

    nav {
      display: flex;
      align-items: center;
      gap: 24px;
    }

    nav a {
      color: var(--text-muted);
      text-decoration: none;
      font-size: 0.95rem;
      font-weight: 500;
      transition: var(--transition);
    }

    nav a:hover {
      color: var(--gold-light);
    }

    .btn {
      display: inline-flex;
      align-items: center;
      justify-content: center;
      gap: 8px;
      padding: 12px 22px;
      border-radius: 12px;
      font-family: inherit;
      font-weight: 700;
      font-size: 0.95rem;
      cursor: pointer;
      border: none;
      text-decoration: none;
      transition: var(--transition);
    }

    .btn-gold {
      background: linear-gradient(135deg, var(--gold-light), var(--gold));
      color: #0b0d10;
      box-shadow: 0 10px 26px rgba(212, 175, 55, 0.25);
    }

    .btn-gold:hover {
      transform: translateY(-2px);
      box-shadow: 0 14px 30px rgba(212, 175, 55, 0.38);
    }

    .btn-ghost {
      background: rgba(255, 255, 255, 0.04);
      color: var(--text-main);
      border: 1px solid var(--border-subtle);
    }

    .btn-ghost:hover {
      border-color: var(--border-gold);
      background: var(--gold-soft);
    }

    /* القسم البطولي */
    .hero {
      padding: 64px 0 48px;
      display: grid;
      grid-template-columns: 1.15fr 0.85fr;
      gap: 36px;
      align-items: center;
    }

    .badge {
      display: inline-flex;
      align-items: center;
      gap: 8px;
      padding: 7px 14px;
      border-radius: 999px;
      background: var(--gold-soft);
      border: 1px solid var(--border-gold);
      color: var(--gold-light);
      font-size: 0.85rem;
      font-weight: 700;
      margin-bottom: 18px;
    }

    .hero h1 {
      font-family: 'Amiri', serif;
      font-size: clamp(2.1rem, 4.2vw, 3.4rem);
      line-height: 1.25;
      margin-bottom: 18px;
    }

    .hero h1 span {
      color: var(--gold-light);
    }

    .hero p {
      color: var(--text-muted);
      font-size: 1.05rem;
      margin-bottom: 28px;
      max-width: 620px;
    }

    .hero-actions {
      display: flex;
      flex-wrap: wrap;
      gap: 14px;
      margin-bottom: 36px;
    }

    .stats-grid {
      display: grid;
      grid-template-columns: repeat(3, 1fr);
      gap: 14px;
    }

    .stat-box {
      background: var(--bg-card);
      border: 1px solid var(--border-subtle);
      border-radius: var(--radius-md);
      padding: 16px;
    }

    .stat-box strong {
      display: block;
      font-size: 1.45rem;
      color: var(--gold-light);
      font-weight: 800;
    }

    .stat-box span {
      font-size: 0.84rem;
      color: var(--text-muted);
    }

    .hero-visual {
      background: linear-gradient(160deg, rgba(212, 175, 55, 0.14), rgba(23, 28, 36, 0.92));
      border: 1px solid var(--border-gold);
      border-radius: var(--radius-lg);
      padding: 28px;
      box-shadow: var(--shadow-luxury);
      position: relative;
      overflow: hidden;
    }

    .hero-visual::after {
      content: "";
      position: absolute;
      inset: -40% auto auto -40%;
      width: 240px;
      height: 240px;
      border-radius: 50%;
      background: rgba(212, 175, 55, 0.12);
      filter: blur(45px);
      pointer-events: none;
    }

    .pillar-list {
      display: grid;
      gap: 14px;
      position: relative;
      z-index: 1;
    }

    .pillar-item {
      background: rgba(11, 13, 16, 0.65);
      border: 1px solid var(--border-subtle);
      border-radius: var(--radius-md);
      padding: 15px 16px;
      display: flex;
      align-items: flex-start;
      gap: 14px;
    }

    .pillar-icon {
      width: 40px;
      height: 40px;
      border-radius: 10px;
      background: var(--gold-soft);
      border: 1px solid var(--border-gold);
      display: grid;
      place-items: center;
      color: var(--gold-light);
      font-weight: 800;
      flex-shrink: 0;
    }

    .pillar-item h3 {
      font-size: 1rem;
      margin-bottom: 3px;
    }

    .pillar-item p {
      font-size: 0.86rem;
      color: var(--text-muted);
      margin: 0;
    }

    /* العناوين العامة للأقسام */
    section {
      padding: 64px 0;
    }

    .section-head {
      text-align: center;
      max-width: 720px;
      margin: 0 auto 42px;
    }

    .section-head span {
      color: var(--gold-light);
      font-weight: 700;
      font-size: 0.9rem;
      display: block;
      margin-bottom: 8px;
    }

    .section-head h2 {
      font-family: 'Amiri', serif;
      font-size: clamp(1.75rem, 3.2vw, 2.55rem);
      margin-bottom: 10px;
    }

    .section-head p {
      color: var(--text-muted);
    }

    /* شبكة الخدمات */
    .services-grid {
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(290px, 1fr));
      gap: 20px;
    }

    .service-card {
      background: var(--bg-card);
      border: 1px solid var(--border-subtle);
      border-radius: var(--radius-lg);
      padding: 24px;
      transition: var(--transition);
      display: flex;
      flex-direction: column;
      justify-content: space-between;
    }

    .service-card:hover {
      transform: translateY(-5px);
      border-color: var(--border-gold);
      background: var(--bg-card-hover);
      box-shadow: var(--shadow-luxury);
    }

    .service-top {
      display: flex;
      align-items: center;
      justify-content: space-between;
      margin-bottom: 14px;
    }

    .service-tag {
      font-size: 0.78rem;
      padding: 4px 10px;
      border-radius: 999px;
      background: var(--gold-soft);
      color: var(--gold-light);
      font-weight: 700;
    }

    .service-card h3 {
      font-size: 1.2rem;
      margin-bottom: 10px;
    }

    .service-card p {
      color: var(--text-muted);
      font-size: 0.93rem;
      margin-bottom: 16px;
    }

    .service-bullets {
      list-style: none;
      display: grid;
      gap: 7px;
      font-size: 0.87rem;
      color: #d6dce6;
      border-top: 1px solid var(--border-subtle);
      padding-top: 14px;
    }

    .service-bullets li::before {
      content: "✦ ";
      color: var(--gold-light);
      font-weight: bold;
    }

    /* نظام التخطيط والتقدير التفاعلي */
    .planner-box {
      background: var(--bg-surface);
      border: 1px solid var(--border-gold);
      border-radius: var(--radius-lg);
      padding: 30px;
      box-shadow: var(--shadow-luxury);
      display: grid;
      grid-template-columns: 1.15fr 0.85fr;
      gap: 28px;
    }

    .options-grid {
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(190px, 1fr));
      gap: 12px;
      margin: 16px 0 22px;
    }

    .option-chip {
      background: var(--bg-card);
      border: 1px solid var(--border-subtle);
      border-radius: 12px;
      padding: 13px 14px;
      cursor: pointer;
      transition: var(--transition);
      display: flex;
      align-items: center;
      justify-content: space-between;
      gap: 8px;
      user-select: none;
    }

    .option-chip.active {
      border-color: var(--gold);
      background: var(--gold-soft);
      color: var(--gold-light);
    }

    .option-chip span {
      font-size: 0.92rem;
      font-weight: 700;
    }

    .option-chip small {
      font-size: 0.78rem;
      color: var(--text-muted);
    }

    .option-chip.active small {
      color: var(--gold-light);
    }

    .range-wrap {
      background: var(--bg-card);
      border: 1px solid var(--border-subtle);
      border-radius: var(--radius-md);
      padding: 16px 18px;
    }

    .range-header {
      display: flex;
      justify-content: space-between;
      margin-bottom: 10px;
      font-weight: 700;
    }

    input[type="range"] {
      width: 100%;
      accent-color: var(--gold);
      cursor: pointer;
    }

    .summary-panel {
      background: var(--bg-card);
      border: 1px solid var(--border-subtle);
      border-radius: var(--radius-lg);
      padding: 24px;
      display: flex;
      flex-direction: column;
      justify-content: space-between;
    }

    .summary-list {
      list-style: none;
      display: grid;
      gap: 10px;
      margin: 14px 0 20px;
      max-height: 220px;
      overflow-y: auto;
    }

    .summary-list li {
      display: flex;
      justify-content: space-between;
      font-size: 0.92rem;
      padding-bottom: 8px;
      border-bottom: 1px dashed var(--border-subtle);
    }

    .total-box {
      background: rgba(11, 13, 16, 0.75);
      border: 1px solid var(--border-gold);
      border-radius: var(--radius-md);
      padding: 16px;
      margin-bottom: 16px;
    }

    .total-box strong {
      display: block;
      font-size: 1.35rem;
      color: var(--gold-light);
    }

    .total-box small {
      color: var(--text-muted);
      font-size: 0.8rem;
    }

    /* معرض المشاريع */
    .filter-bar {
      display: flex;
      flex-wrap: wrap;
      justify-content: center;
      gap: 10px;
      margin-bottom: 28px;
    }

    .filter-btn {
      padding: 9px 18px;
      border-radius: 999px;
      background: var(--bg-card);
      color: var(--text-muted);
      border: 1px solid var(--border-subtle);
      font-family: inherit;
      font-weight: 700;
      font-size: 0.88rem;
      cursor: pointer;
      transition: var(--transition);
    }

    .filter-btn.active,
    .filter-btn:hover {
      background: var(--gold);
      color: #0b0d10;
      border-color: var(--gold);
    }

    .projects-grid {
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
      gap: 20px;
    }

    .project-card {
      background: var(--bg-card);
      border: 1px solid var(--border-subtle);
      border-radius: var(--radius-lg);
      overflow: hidden;
      transition: var(--transition);
    }

    .project-card:hover {
      transform: translateY(-4px);
      border-color: var(--border-gold);
    }

    .project-banner {
      height: 135px;
      padding: 18px;
      display: flex;
      align-items: flex-end;
      justify-content: space-between;
      font-weight: 800;
      background: linear-gradient(135deg, rgba(212, 175, 55, 0.24), rgba(18, 22, 28, 0.95));
      border-bottom: 1px solid var(--border-subtle);
    }

    .project-body {
      padding: 20px;
    }

    .project-body h3 {
      font-size: 1.1rem;
      margin-bottom: 8px;
    }

    .project-body p {
      color: var(--text-muted);
      font-size: 0.9rem;
    }

    /* نموذج الطلب */
    .contact-grid {
      display: grid;
      grid-template-columns: 1fr 1.1fr;
      gap: 28px;
      align-items: start;
    }

    .info-card,
    form.request-form {
      background: var(--bg-card);
      border: 1px solid var(--border-subtle);
      border-radius: var(--radius-lg);
      padding: 26px;
    }

    .form-group {
      margin-bottom: 15px;
    }

    .form-group label {
      display: block;
      font-size: 0.9rem;
      font-weight: 700;
      margin-bottom: 6px;
    }

    .form-group input,
    .form-group select,
    .form-group textarea {
      width: 100%;
      padding: 12px 14px;
      border-radius: 11px;
      border: 1px solid var(--border-subtle);
      background: var(--bg-dark);
      color: var(--text-main);
      font-family: inherit;
      font-size: 0.95rem;
    }

    .form-group input:focus,
    .form-group select:focus,
    .form-group textarea:focus {
      outline: none;
      border-color: var(--gold);
    }

    .status-msg {
      margin-top: 14px;
      padding: 12px 14px;
      border-radius: 11px;
      background: rgba(34, 197, 94, 0.12);
      border: 1px solid rgba(34, 197, 94, 0.35);
      color: #86efac;
      font-size: 0.9rem;
      display: none;
    }

    .saved-requests {
      margin-top: 18px;
      display: grid;
      gap: 10px;
    }

    .saved-item {
      background: rgba(11, 13, 16, 0.65);
      border: 1px solid var(--border-subtle);
      border-radius: 12px;
      padding: 12px 14px;
      font-size: 0.86rem;
    }

    footer {
      border-top: 1px solid var(--border-subtle);
      padding: 28px 0;
      margin-top: 30px;
      color: var(--text-muted);
      font-size: 0.9rem;
    }

    .footer-wrap {
      display: flex;
      flex-wrap: wrap;
      justify-content: space-between;
      align-items: center;
      gap: 14px;
    }

    @media (max-width: 920px) {
      .hero,
      .planner-box,
      .contact-grid {
        grid-template-columns: 1fr;
      }

      nav {
        display: none;
      }
    }

    @media (max-width: 560px) {
      .stats-grid {
        grid-template-columns: 1fr;
      }
    }
  </style>
</head>
<body>

  <header>
    <div class="container nav-wrap">
      <a href="#" class="brand">
        <div class="brand-mark">م ش</div>
        <div class="brand-text">
          <strong>شركة معارج الشموخ المتطورة</strong>
          <span>للمقاولات العامة والتشطيبات المتكاملة</span>
        </div>
      </a>
      <nav>
        <a href="#services">الخدمات</a>
        <a href="#planner">حاسبة التقدير</a>
        <a href="#projects">الأعمال</a>
        <a href="#contact">طلب معاينة</a>
      </nav>
      <a href="#contact" class="btn btn-gold">اطلب عرض سعر</a>
    </div>
  </header>

  <main>
    <!-- القسم البطولي -->
    <section class="hero container">
      <div>
        <div class="badge">✦ هندسة متوازنة • تنفيذ فائق الدقة • تسليم موثوق</div>
        <h1>الشموخ في البناء، والاتقان في <span>كل تفصيل منزلي</span></h1>
        <p>
          تتولى <strong>شركة معارج الشموخ المتطورة</strong> جميع أعمال المقاولات العامة للمنازل والمباني:
          من الصبّيات والخرسانات والسباكة الحديثة إلى البلاط والرخام، والدهانات (البوية)، والتشطيبات
          المعمارية المتكاملة بنظام واضح ومدروس.
        </p>
        <div class="hero-actions">
          <a href="#planner" class="btn btn-gold">صمّم باقة مشروعك الآن</a>
          <a href="#services" class="btn btn-ghost">استكشف جميع الخدمات</a>
        </div>
        <div class="stats-grid">
          <div class="stat-box">
            <strong>+180</strong>
            <span>مشروعاً سكنياً ومعمارياً</span>
          </div>
          <div class="stat-box">
            <strong>100%</strong>
            <span>التزام بالمراحل والمعايير</span>
          </div>
          <div class="stat-box">
            <strong>شامل</strong>
            <span>من الأساس حتى التشطيب</span>
          </div>
        </div>
      </div>

      <div class="hero-visual">
        <div class="pillar-list">
          <div class="pillar-item">
            <div class="pillar-icon">01</div>
            <div>
              <h3>متانة إنشائية وصبّيات مضبوطة</h3>
              <p>تنفيذ القواعد، الأعمدة، الجسور، والصبّيات وفق نسب ومقاييس هندسية دقيقة.</p>
            </div>
          </div>
          <div class="pillar-item">
            <div class="pillar-icon">02</div>
            <div>
              <h3>سباكة وعزل دون تسريبات</h3>
              <p>تمديدات تغذية وصرف حديثة واختبارات ضغط وعزل مائي وحراري للمطابخ والحمامات والأسطح.</p>
            </div>
          </div>
          <div class="pillar-item">
            <div class="pillar-icon">03</div>
            <div>
              <h3>بلاط، دهانات (بوية)، وتشطيبات راقية</h3>
              <p>استواء مثالي للبلاط والبورسلان، معالجة جدران احترافية، وبويات داخلية وخارجية تدوم طويلاً.</p>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- قسم الخدمات الشاملة -->
    <section id="services" class="container">
      <div class="section-head">
        <span>منظومة المقاولات العامة</span>
        <h2>كل ما يحتاجه منزلك تحت سقف واحد</h2>
        <p>
          ننسق كل مرحلة بدقة متناهية حتى لا تتضارب الأعمال؛ فالبنية والسباكة والكهرباء تُنفذ بانسجام
          تام قبل البلاط والدهانات والتشطيب النهائي.
        </p>
      </div>

      <div class="services-grid">
        <article class="service-card">
          <div>
            <div class="service-top">
              <span class="service-tag">الهيكل والخرسانة</span>
            </div>
            <h3>الصبّيات والأعمال الإنشائية</h3>
            <p>تنفيذ الصبّيات الخرسانية، الأرضيات، الأسقف، القواعد، وتجهيز الميول والمناسيب بدقة.</p>
          </div>
          <ul class="service-bullets">
            <li>صبّيات أرضيات المنازل والمواقف والأسطح</li>
            <li>ضبط الاستواء والميول الهندسية</li>
            <li>معالجة وتدعيم الأسطح الخرسانية</li>
          </ul>
        </article>

        <article class="service-card">
          <div>
            <div class="service-top">
              <span class="service-tag">التأسيس والعزل</span>
            </div>
            <h3>السباكة والتمديدات الصحية</h3>
            <p>تأسيس وصيانة شبكات المياه والصرف الصحي بأعلى كفاءة، وتركيب الأدوات الصحية باحتراف.</p>
          </div>
          <ul class="service-bullets">
            <li>تمديدات المياه الساخنة والباردة وشبكات الصرف</li>
            <li>عزل مائي للحمامات والمطابخ والأسطح</li>
            <li>تركيب المغاسل، الخلاطات، الخزانات، والسخانات</li>
          </ul>
        </article>

        <article class="service-card">
          <div>
            <div class="service-top">
              <span class="service-tag">الأرضيات والجدران</span>
            </div>
            <h3>البلاط والبورسلان والرخام</h3>
            <p>تركيب جميع أنواع البلاط والسيراميك والبورسلان والرخام بخطوط متوازنة وتشطيب نظيف.</p>
          </div>
          <ul class="service-bullets">
            <li>بلاط الصالات، الغرف، المطابخ، والحمامات</li>
            <li>وزرات متناسقة وترويبة مقاومة للرطوبة</li>
            <li>أعمال الرخام والدرج والمداخل</li>
          </ul>
        </article>

        <article class="service-card">
          <div>
            <div class="service-top">
              <span class="service-tag">الجماليات واللمسات</span>
            </div>
            <h3>الدهانات (البوية) والديكور</h3>
            <p>تجهيز الجدران بالمعجون والصنفرة وتطبيق أرقى الدهانات الداخلية والخارجية بألوان متناغمة.</p>
          </div>
          <ul class="service-bullets">
            <li>بوية بلاستيكية، نصف لمعة، ومطفي فاخر</li>
            <li>دهانات خارجية مقاومة للعوامل الجوية</li>
            <li>أسقف جبسية (جبس بورد) وإضاءات مخفية</li>
          </ul>
        </article>

        <article class="service-card">
          <div>
            <div class="service-top">
              <span class="service-tag">التشطيب الكامل</span>
            </div>
            <h3>التشطيبات المنزلية المتكاملة</h3>
            <p>تحويل العظم أو المساحات القديمة إلى منازل جاهزة للسكن بتشطيب متوازن ومريح للعين.</p>
          </div>
          <ul class="service-bullets">
            <li>تشطيب الشقق والفلل والملاحق والملحقات المنزلية</li>
            <li>أعمال الأبواب، النوافذ، والنجارة والألمنيوم</li>
            <li>تناسق الألوان والإضاءة والمواد</li>
          </ul>
        </article>

        <article class="service-card">
          <div>
            <div class="service-top">
              <span class="service-tag">المقاولات العامة</span>
            </div>
            <h3>إصلاحات وترميم وصيانة شاملة</h3>
            <p>معالجة التشققات، تحديث المنازل القديمة، وتنفيذ أي احتياج منزلي أو تجاري بجودة عالية.</p>
          </div>
          <ul class="service-bullets">
            <li>ترميم شامل للمنازل والمباني القائمة</li>
            <li>تحديث الحمامات والمطابخ بالكامل</li>
            <li>إشراف هندسي وجدولة واضحة للتنفيذ</li>
          </ul>
        </article>
      </div>
    </section>

    <!-- حاسبة التقدير التفاعلية -->
    <section id="planner" class="container">
      <div class="section-head">
        <span>نظام التقدير المبدئي</span>
        <h2>احسب نطاق مشروعك بوضوح</h2>
        <p>
          اختر البنود التي تحتاجها وحدد المساحة التقريبية لتكوين صورة أولية منظمة قبل المعاينة الميدانية.
        </p>
      </div>

      <div class="planner-box">
        <div>
          <h3>1. اختر بنود المقاولات المطلوبة:</h3>
          <div class="options-grid" id="optionsGrid">
            <div class="option-chip active" data-name="صبّيات وخرسانات" data-rate="35">
              <span>صبّيات وخرسانات</span>
              <small>35 / م²</small>
            </div>
            <div class="option-chip active" data-name="السباكة والعزل" data-rate="28">
              <span>السباكة والعزل</span>
              <small>28 / م²</small>
            </div>
            <div class="option-chip active" data-name="البلاط والبورسلان" data-rate="30">
              <span>البلاط والبورسلان</span>
              <small>30 / م²</small>
            </div>
            <div class="option-chip active" data-name="الدهانات (البوية)" data-rate="22">
              <span>الدهانات (البوية)</span>
              <small>22 / م²</small>
            </div>
            <div class="option-chip" data-name="الجبس والديكورات" data-rate="24">
              <span>الجبس والديكورات</span>
              <small>24 / م²</small>
            </div>
            <div class="option-chip" data-name="ترميم وتشطيب شامل" data-rate="45">
              <span>ترميم وتشطيب شامل</span>
              <small>45 / م²</small>
            </div>
          </div>

          <div class="range-wrap">
            <div class="range-header">
              <span>2. المساحة التقريبية:</span>
              <span id="areaValue">150 م²</span>
            </div>
            <input type="range" id="areaRange" min="30" max="1000" step="10" value="150" />
          </div>
        </div>

        <div class="summary-panel">
          <div>
            <h3>ملخص التقدير التفاعلي</h3>
            <ul class="summary-list" id="summaryList"></ul>
          </div>

          <div>
            <div class="total-box">
              <small>التقدير الأولي الإجمالي (نطاق استرشادي)</small>
              <strong id="totalEstimate">18,450</strong>
              <small>يعتمد السعر النهائي المعتمد على المعاينة ونوع المواد المختارة.</small>
            </div>
            <a href="#contact" class="btn btn-gold" style="width: 100%;" id="transferToFormBtn">
              اعتماد هذا النطاق وطلب معاينة
            </a>
          </div>
        </div>
      </div>
    </section>

    <!-- معرض المشاريع -->
    <section id="projects" class="container">
      <div class="section-head">
        <span>نماذج من التنفيذ</span>
        <h2>مشاريع وأعمال بمستوى راقٍ</h2>
        <p>تصفّح تصنيفات الأعمال المختلفة لتتعرّف على تنوع قدراتنا في البناء والتشطيب.</p>
      </div>

      <div class="filter-bar" id="filterBar">
        <button class="filter-btn active" data-filter="all">الكل</button>
        <button class="filter-btn" data-filter="concrete">الصبّيات</button>
        <button class="filter-btn" data-filter="plumbing">السباكة</button>
        <button class="filter-btn" data-filter="tiles">البلاط</button>
        <button class="filter-btn" data-filter="paint">الدهانات (البوية)</button>
      </div>

      <div class="projects-grid" id="projectsGrid">
        <article class="project-card" data-category="concrete">
          <div class="project-banner">
            <span>صبّية أرضيات وسطح</span>
            <span>✦</span>
          </div>
          <div class="project-body">
            <h3>تنفيذ صبّيات فيلا سكنية</h3>
            <p>ضبط دقيق للمناسيب والميول مع تجهيز السطح لمراحل العزل والتشطيب اللاحقة.</p>
          </div>
        </article>

        <article class="project-card" data-category="plumbing">
          <div class="project-banner">
            <span>شبكة مياه وعزل</span>
            <span>✦</span>
          </div>
          <div class="project-body">
            <h3>تأسيس سباكة وحمامات متكاملة</h3>
            <p>تمديدات مرتبة، عزل مائي محكم، واختبار ضغط كامل لضمان راحة طويلة الأمد.</p>
          </div>
        </article>

        <article class="project-card" data-category="tiles">
          <div class="project-banner">
            <span>بورسلان ووزرات</span>
            <span>✦</span>
          </div>
          <div class="project-body">
            <h3>تبليط صالات ومجالس راقية</h3>
            <p>فواصل متساوية وتناسق هندسي للقطع مع تشطيب أنيق يبرز اتساع المساحات.</p>
          </div>
        </article>

        <article class="project-card" data-category="paint">
          <div class="project-banner">
            <span>بوية داخلية وخارجية</span>
            <span>✦</span>
          </div>
          <div class="project-body">
            <h3>دهانات وتشطيب جدران منزلية</h3>
            <p>تأسيس ناعم للجدران واختيار ألوان متوازنة تمنح المنزل إشراقة وهدوءاً بصرياً.</p>
          </div>
        </article>
      </div>
    </section>

    <!-- التواصل وطلب المعاينة -->
    <section id="contact" class="container">
      <div class="section-head">
        <span>ابدأ مشروعك بثقة</span>
        <h2>طلب معاينة أو عرض سعر</h2>
        <p>أدخل بياناتك وتفاصيل مشروعك وسيتم حفظ الطلب مباشرة في سجل المتصفح للمراجعة.</p>
      </div>

      <div class="contact-grid">
        <div class="info-card">
          <h3>شركة معارج الشموخ المتطورة</h3>
          <p style="color: var(--text-muted); margin: 10px 0 18px;">
            نقدم حلول مقاولات عامة متكاملة للأفراد والمنازل والمنشآت، مع اهتمام خاص بجودة التفاصيل،
            وضوح المراحل، والالتزام بالاتفاق.
          </p>
          <ul class="service-bullets">
            <li>معاينة وتقييم احتياجات المشروع بدقة</li>
            <li>تنفيذ الصبّيات، السباكة، البلاط، البوية، وكافة التشطيبات</li>
            <li>متابعة مستمرة حتى التسليم النهائي</li>
          </ul>

          <div class="saved-requests" id="savedRequests"></div>
        </div>

        <form class="request-form" id="requestForm">
          <div class="form-group">
            <label for="clientName">الاسم الكامل</label>
            <input type="text" id="clientName" placeholder="مثال: محمد أحمد" required />
          </div>

          <div class="form-group">
            <label for="clientPhone">رقم التواصل</label>
            <input type="tel" id="clientPhone" placeholder="أدخل رقم الهاتف" required />
          </div>

          <div class="form-group">
            <label for="serviceType">الخدمة الرئيسية المطلوبة</label>
            <select id="serviceType">
              <option value="مقاولات عامة وتشطيب كامل">مقاولات عامة وتشطيب كامل</option>
              <option value="الصبّيات والأعمال الإنشائية">الصبّيات والأعمال الإنشائية</option>
              <option value="السباكة والعزل">السباكة والعزل</option>
              <option value="البلاط والبورسلان">البلاط والبورسلان</option>
              <option value="الدهانات (البوية) والديكور">الدهانات (البوية) والديكور</option>
            </select>
          </div>

          <div class="form-group">
            <label for="projectNotes">تفاصيل المنزل أو المشروع</label>
            <textarea id="projectNotes" rows="4" placeholder="اكتب المساحة التقريبية، عدد الغرف أو الحمامات، أو أي ملاحظات إضافية..."></textarea>
          </div>

          <button type="submit" class="btn btn-gold" style="width: 100%;">إرسال طلب المعاينة</button>
          <div class="status-msg" id="statusMsg"></div>
        </form>
      </div>
    </section>
  </main>

  <footer>
    <div class="container footer-wrap">
      <strong>شركة معارج الشموخ المتطورة — جميع المقاولات العامة</strong>
      <span id="yearSpan"></span>
    </div>
  </footer>

  <script>
    // السنة الحالية
    document.getElementById('yearSpan').textContent = `© ${new Date().getFullYear()} جميع الحقوق محفوظة`;

    // نظام الحاسبة التقديرية التفاعلية
    const chips = document.querySelectorAll('.option-chip');
    const areaRange = document.getElementById('areaRange');
    const areaValue = document.getElementById('areaValue');
    const summaryList = document.getElementById('summaryList');
    const totalEstimate = document.getElementById('totalEstimate');
    const transferBtn = document.getElementById('transferToFormBtn');

    chips.forEach((chip) => {
      chip.addEventListener('click', () => {
        chip.classList.toggle('active');
        updateEstimate();
      });
    });

    areaRange.addEventListener('input', updateEstimate);

    function updateEstimate() {
      const area = Number(areaRange.value);
      areaValue.textContent = `${area} م²`;

      summaryList.innerHTML = '';
      let total = 0;
      const selectedNames = [];

      chips.forEach((chip) => {
        if (chip.classList.contains('active')) {
          const name = chip.dataset.name;
          const rate = Number(chip.dataset.rate);
          const cost = area * rate;
          total += cost;
          selectedNames.push(name);

          const li = document.createElement('li');
          li.innerHTML = `<span>${name}</span><strong>${cost.toLocaleString()}</strong>`;
          summaryList.appendChild(li);
        }
      });

      if (selectedNames.length === 0) {
        summaryList.innerHTML = `<li style="color: var(--text-muted);">اختر بنداً واحداً على الأقل لعرض التقدير</li>`;
      }

      totalEstimate.textContent = total.toLocaleString();

      transferBtn.onclick = () => {
        const notesField = document.getElementById('projectNotes');
        notesField.value = `المساحة التقريبية: ${area} م² | البنود المختارة: ${selectedNames.join('، ') || 'غير محدد'} | التقدير الأولي: ${total.toLocaleString()}`;
      };
    }

    updateEstimate();

    // فلترة المشاريع
    const filterBtns = document.querySelectorAll('.filter-btn');
    const projectCards = document.querySelectorAll('.project-card');

    filterBtns.forEach((btn) => {
      btn.addEventListener('click', () => {
        filterBtns.forEach((b) => b.classList.remove('active'));
        btn.classList.add('active');

        const filter = btn.dataset.filter;
        projectCards.forEach((card) => {
          const show = filter === 'all' || card.dataset.category === filter;
          card.style.display = show ? 'block' : 'none';
        });
      });
    });

    // حفظ وعرض طلبات المعاينة محلياً
    const requestForm = document.getElementById('requestForm');
    const statusMsg = document.getElementById('statusMsg');
    const savedRequestsBox = document.getElementById('savedRequests');
    const STORAGE_KEY = 'maarij_alshumukh_requests_v1';

    function renderSavedRequests() {
      const items = JSON.parse(localStorage.getItem(STORAGE_KEY) || '[]');
      if (!items.length) {
        savedRequestsBox.innerHTML = '';
        return;
      }

      savedRequestsBox.innerHTML = `<strong style="font-size:0.92rem; color:var(--gold-light);">الطلبات المحفوظة على هذا الجهاز:</strong>`;
      items.slice(-3).reverse().forEach((item) => {
        const div = document.createElement('div');
        div.className = 'saved-item';
        div.innerHTML = `<strong>${item.name}</strong> — <span>${item.service}</span><br><small style="color:var(--text-muted);">${item.phone} • ${item.date}</small>`;
        savedRequestsBox.appendChild(div);
      });
    }

    requestForm.addEventListener('submit', (e) => {
      e.preventDefault();
      const name = document.getElementById('clientName').value.trim();
      const phone = document.getElementById('clientPhone').value.trim();
      const service = document.getElementById('serviceType').value;
      const notes = document.getElementById('projectNotes').value.trim();

      const items = JSON.parse(localStorage.getItem(STORAGE_KEY) || '[]');
      items.push({
        name,
        phone,
        service,
        notes,
        date: new Date().toLocaleDateString('ar-EG')
      });
      localStorage.setItem(STORAGE_KEY, JSON.stringify(items));

      statusMsg.style.display = 'block';
      statusMsg.textContent = `تم تسجيل طلبك باسم "${name}" بنجاح ضمن سجل المتصفح.`;
      requestForm.reset();
      updateEstimate();
      renderSavedRequests();
    });

    renderSavedRequests();
  </script>
</body>
</html>