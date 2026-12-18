/* أوتو إيجيبت ماركت — listing app (vanilla JS) */

const BASE_CARS = [
  { id:'a1', brand:'بايك', model:'X35', year:2026, trim:'Luxury · كسر زيرو', km:16000, price:830000, monthly:13427,
    gear:'أوتوماتيك', fuel:'بنزين', city:'الجيزة', dealer:'الأوتو مول', verified:true, photos:18, img:'img/baic-x35.jpg',
    badges:['insp','p360'], cond:'used', phone:'01001234567',
    desc:'عربية كسر زيرو، ماشية 16 ألف كم بس، صيانة دورية في التوكيل وفاتورة الفحص موجودة. فبريكا بالكامل من غير أي دهان أو حوادث، والكاوتش أصلي.' },
  { id:'a2', brand:'إم جي', model:'5', year:2025, trim:'Comfort · كسر زيرو', km:26000, price:900000, monthly:14559,
    gear:'أوتوماتيك', fuel:'بنزين', city:'القاهرة', dealer:'كار سيتي', verified:true, photos:12, img:'img/mg5.jpg',
    badges:['prem','insp'], cond:'used', phone:'01002234567',
    desc:'موديل 2025، استخدام شخصي، الحالة زي الجديدة. الضمان ساري في التوكيل لحد 2028، والرخصة سنة كاملة.' },
  { id:'a3', brand:'رينو', model:'لوجان', year:2021, trim:'1.6 A/T Dynamic', km:86500, price:570000, monthly:9221,
    gear:'أوتوماتيك', fuel:'بنزين', city:'القاهرة', dealer:'معرض النيل للسيارات', verified:true, photos:9, img:'img/logan.jpg',
    badges:['insp'], cond:'used', phone:'01003234567',
    desc:'عربية أول يد، ماشية 86,500 كم، صيانتها كلها متسجلة. تكييف تلاجة، سنتر لوك، وحساسات خلفية. جاهزة للنقل فورًا.' },
  { id:'a4', brand:'بي ام دبليو', model:'320i', year:2021, trim:'Sport Line · فبريكا بالكامل', km:175000, price:1600000, monthly:null,
    gear:'أوتوماتيك', fuel:'بنزين', city:'القاهرة', dealer:'مصر كار للتجارة', verified:true, photos:22, img:'img/bmw320.jpg',
    badges:['insp','p360'], cond:'used', phone:'01004234567',
    desc:'فبريكا بالكامل، تقرير الفحص متاح على المنصة. صيانة دورية في التوكيل، وفرش جلد أصلي بحالة ممتازة. قابلة للبدل بعربية أقل.' },
  { id:'a5', brand:'هافال', model:'H6', year:2026, trim:'Ultra · كسر زيرو', km:5000, price:1485000, monthly:24022,
    gear:'أوتوماتيك', fuel:'بنزين', city:'دمياط', dealer:'الأهرام للسيارات', verified:true, photos:31, img:'img/haval-h6.jpg',
    badges:['prem','p360'], cond:'used', phone:'01005234567',
    desc:'5 آلاف كم بس، موديل 2026، فئة Ultra بأعلى تجهيز. سقف بانوراما، كاميرا 360، ومقاعد جلد مدفأة. الضمان كامل.' },
  { id:'a6', brand:'مرسيدس', model:'E200', year:2021, trim:'AMG Kit · فبريكا بالكامل', km:85000, price:3400000, monthly:55001,
    gear:'أوتوماتيك', fuel:'بنزين', city:'القاهرة', dealer:'برستيج كارز', verified:true, photos:24, img:'img/e200.jpg',
    badges:['insp'], cond:'used', phone:'01006234567',
    desc:'E200 موديل 2021 بكيت AMG، حالة الوكالة. صيانة كاملة في التوكيل، تقرير فحص 200 نقطة معتمد، وإمكانية التقسيط حتى 60 شهر.' },
  { id:'a7', brand:'أودي', model:'Q3', year:2024, trim:'S line · كسر زيرو', km:29000, price:2650000, monthly:42868,
    gear:'أوتوماتيك', fuel:'بنزين', city:'الجيزة', dealer:'أوتو سمارت', verified:true, photos:27, img:'img/q3.jpg',
    badges:['insp','p360'], cond:'used', phone:'01007234567',
    desc:'Q3 موديل 2024، 29 ألف كم، S line. الضمان ساري، والعربية في معرض جاهز للمعاينة في أي وقت.' },
  { id:'a8', brand:'لاند روفر', model:'رانج روفر', year:2020, trim:'Vogue · فبريكا بالكامل', km:160000, price:3100000, monthly:null,
    gear:'أوتوماتيك', fuel:'ديزل', city:'الإسكندرية', dealer:'رويال موتورز', verified:true, photos:20, img:'img/range-rover.jpg',
    badges:['insp'], cond:'used', phone:'01008234567',
    desc:'رانج روفر فوج موديل 2020، صيانة دورية في التوكيل وفواتير محفوظة. قابلة للبدل، والمعاينة في الإسكندرية بموعد مسبق.' },
  { id:'a9', brand:'أوبل', model:'إنسيجنيا', year:2014, trim:'Cosmo · حالة ممتازة', km:77000, price:900000, monthly:null,
    gear:'أوتوماتيك', fuel:'بنزين', city:'الإسكندرية', dealer:'السلام أوتو', verified:true, photos:14, img:'img/insignia.jpg',
    badges:['insp'], cond:'used', phone:'01009234567',
    desc:'عربية حالتها ممتازة، ماشية 77 ألف كم بس، السعر قابل للتفاوض. تكييف وفتحة سقف وجنوط أصلية.' }
];

const LS_LISTINGS = 'autoegypt_listings_v1';
const LS_FAVS = 'autoegypt_favs_v1';

const $ = (s, r = document) => r.querySelector(s);
const $$ = (s, r = document) => [...r.querySelectorAll(s)];
const fmt = n => Number(n).toLocaleString('en-US');

function loadUserCars() {
  try { return JSON.parse(localStorage.getItem(LS_LISTINGS) || '[]'); } catch (e) { return []; }
}
function saveUserCars(list) {
  try { localStorage.setItem(LS_LISTINGS, JSON.stringify(list)); } catch (e) {
    toast('مساحة التخزين اتملّت — جرّب صورة أصغر');
  }
}
function loadFavs() {
  try { return new Set(JSON.parse(localStorage.getItem(LS_FAVS) || '[]')); } catch (e) { return new Set(); }
}
function saveFavs() {
  try { localStorage.setItem(LS_FAVS, JSON.stringify([...favs])); } catch (e) {}
}

let userCars = loadUserCars();
let favs = loadFavs();
let favOnly = false;

const state = {
  q: '', brands: new Set(), yearFrom: null, yearTo: null, priceFrom: null, priceTo: null,
  kmMax: null, gears: new Set(), fuels: new Set(), city: '', sort: 'new', cond: 'used'
};

const allCars = () => [...userCars, ...BASE_CARS];

/* ---------------- filtering ---------------- */
function matches(c) {
  const s = state;
  if (s.cond === 'new' && c.cond !== 'new') return false;
  if (s.cond === 'used' && c.cond !== 'used') return false;
  if (favOnly && !favs.has(c.id)) return false;
  if (s.brands.size && !s.brands.has(c.brand)) return false;
  if (s.yearFrom && c.year < s.yearFrom) return false;
  if (s.yearTo && c.year > s.yearTo) return false;
  if (s.priceFrom && c.price < s.priceFrom) return false;
  if (s.priceTo && c.price > s.priceTo) return false;
  if (s.kmMax && c.km > s.kmMax) return false;
  if (s.gears.size && !s.gears.has(c.gear)) return false;
  if (s.fuels.size && !s.fuels.has(c.fuel)) return false;
  if (s.city && c.city !== s.city) return false;
  if (s.q) {
    const hay = [c.brand, c.model, c.trim, c.city, c.year, c.dealer].join(' ').toLowerCase();
    if (!s.q.toLowerCase().split(/\s+/).every(t => hay.includes(t))) return false;
  }
  return true;
}

function sorted(list) {
  const l = [...list];
  switch (state.sort) {
    case 'price-asc': l.sort((a, b) => a.price - b.price); break;
    case 'price-desc': l.sort((a, b) => b.price - a.price); break;
    case 'km-asc': l.sort((a, b) => a.km - b.km); break;
    case 'year-desc': l.sort((a, b) => b.year - a.year); break;
    default: l.sort((a, b) => (b.createdAt || 0) - (a.createdAt || 0));
  }
  return l;
}

/* ---------------- rendering ---------------- */
const ICONS = {
  pin: '<svg width="10" height="10" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 21s-6-5.2-6-10a6 6 0 1 1 12 0c0 4.8-6 10-6 10z"/><circle cx="12" cy="11" r="2"/></svg>',
  cam: '<svg width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="3" y="6" width="18" height="13" rx="2"/><path d="M8 6l1.6-2h4.8L16 6"/></svg>',
  heart: '<svg width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.9"><path d="M12 20s-7-4.4-7-9.3A3.9 3.9 0 0 1 12 8a3.9 3.9 0 0 1 7 2.7C19 15.6 12 20 12 20z"/></svg>',
  heartFull: '<svg width="15" height="15" viewBox="0 0 24 24" fill="currentColor" stroke="currentColor" stroke-width="1.6"><path d="M12 20s-7-4.4-7-9.3A3.9 3.9 0 0 1 12 8a3.9 3.9 0 0 1 7 2.7C19 15.6 12 20 12 20z"/></svg>',
  check: '<svg width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.6"><path d="M5 13l4 4L19 7"/></svg>',
  wa: '<svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.9"><path d="M20 12a8 8 0 0 1-11.7 7.1L4 20l1-4.1A8 8 0 1 1 20 12z"/></svg>',
  phone: '<svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.9"><path d="M6.5 3.5h3l1.4 3.6-2 1.4a11 11 0 0 0 5.6 5.6l1.4-2 3.6 1.4v3a2 2 0 0 1-2.2 2A16.5 16.5 0 0 1 4.5 5.7a2 2 0 0 1 2-2.2z"/></svg>',
  back: '<svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2"><path d="M10 6l6 6-6 6"/></svg>'
};

function badgeHTML(c) {
  let h = '';
  if (c.badges && c.badges.includes('prem')) h += '<span class="bg prem">مميز</span>';
  if (c.badges && c.badges.includes('insp')) h += '<span class="bg insp">مفحوصة</span>';
  if (c.badges && c.badges.includes('p360')) h += '<span class="bg p360">360°</span>';
  return h;
}

function cardHTML(c) {
  const photo = c.img
    ? `<img src="${c.img}" alt="${c.brand} ${c.model} ${c.year}" loading="lazy">`
    : `<div class="nophoto">لا توجد صورة</div>`;
  const inst = c.monthly
    ? `<div class="inst"><span class="tag">تقسيط</span> من <b class="num">${fmt(c.monthly)}</b> ج.م/شهر</div>`
    : `<div class="inst">${c.priceNegotiable ? 'السعر قابل للتفاوض' : 'تواصل مع البائع للتفاصيل'}</div>`;
  return `
  <article class="card" data-id="${c.id}">
    <div class="ph">${photo}
      <div class="badges">${badgeHTML(c)}</div>
      <button class="fav" data-fav="${c.id}" aria-label="أضف للمفضلة">${favs.has(c.id) ? ICONS.heartFull : ICONS.heart}</button>
      <span class="shots">${ICONS.cam}${c.photos ? c.photos + ' صورة' : 'صورة واحدة'}</span>
      <span class="city">${ICONS.pin}${c.city}</span>
    </div>
    <div class="cbody">
      <div class="ctitle">${c.brand} ${c.model} ${c.year}</div>
      <div class="ctrim">${c.trim || '—'}</div>
      <div class="specs"><span class="num">${fmt(c.km)} كم</span><i>·</i><span class="num">${c.year}</span><i>·</i><span>${c.gear}</span><i>·</i><span>${c.fuel}</span></div>
      <div class="price">
        <div><div class="p num">${fmt(c.price)} <span>ج.م</span></div>${inst}</div>
      </div>
      <div class="dealer"><span class="av">${(c.dealer || 'م').trim().charAt(0)}</span>${c.dealer || 'بائع خاص'}
        ${c.verified ? `<span class="vf">${ICONS.check}موثّق</span>` : ''}</div>
      <div class="cbtns">
        <button class="cbtn wa" data-act="wa">${ICONS.wa}واتساب</button>
        <button class="cbtn call" data-act="call">${ICONS.phone}اتصال</button>
      </div>
    </div>
  </article>`;
}

function renderBrands() {
  const counts = {};
  allCars().forEach(c => { if (c.cond === 'used' || state.cond === 'all') counts[c.brand] = (counts[c.brand] || 0) + 1; });
  const brands = Object.keys(counts).sort((a, b) => counts[b] - counts[a]);
  $('#brandList').innerHTML = brands.map(b => `
    <label class="opt${state.brands.has(b) ? ' sel' : ''}">
      <input type="checkbox" name="brand" value="${b}" ${state.brands.has(b) ? 'checked' : ''}>
      <span class="c"><svg width="10" height="10" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="3.4"><path d="M5 13l4 4L19 7"/></svg></span>${b}
    </label>`).join('');
}

function renderFuels() {
  const counts = {};
  allCars().forEach(c => { counts[c.fuel] = (counts[c.fuel] || 0) + 1; });
  const order = ['بنزين', 'ديزل', 'هايبرد', 'كهربائي'].filter(f => counts[f]);
  $('#fuelList').innerHTML = order.map(f => `
    <label class="opt${state.fuels.has(f) ? ' sel' : ''}">
      <input type="checkbox" name="fuel" value="${f}" ${state.fuels.has(f) ? 'checked' : ''}>
      <span class="c"><svg width="10" height="10" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="3.4"><path d="M5 13l4 4L19 7"/></svg></span>${f}
    </label>`).join('');
}

function renderCities() {
  const cities = [...new Set(allCars().map(c => c.city))].sort();
  const sel = $('#citySel');
  sel.innerHTML = '<option value="">كل المدن</option>' + cities.map(c => `<option value="${c}"${state.city === c ? ' selected' : ''}>${c}</option>`).join('');
  const f = $('#fCity');
  if (f) f.innerHTML = cities.map(c => `<option>${c}</option>`).join('');
}

function render() {
  const list = sorted(allCars().filter(matches));
  $('#grid').innerHTML = list.map(cardHTML).join('');
  $('#resultCount').textContent = fmt(list.length);
  $('#filterCount').textContent = fmt(list.length);
  $('#emptyState').classList.toggle('hidden', list.length > 0);
  $('#grid').classList.toggle('hidden', list.length === 0);

  const used = allCars().filter(c => c.cond === 'used');
  $('#gearA').textContent = used.filter(c => c.gear === 'أوتوماتيك').length;
  $('#gearM').textContent = used.filter(c => c.gear === 'مانيوال').length;
}

/* ---------------- detail ---------------- */
function openDetail(id) {
  const c = allCars().find(x => x.id === id);
  if (!c) return;
  const photo = c.img ? `<img src="${c.img}" alt="${c.brand} ${c.model}">` : `<div class="nophoto" style="height:100%">لا توجد صورة</div>`;
  const related = sorted(allCars().filter(x => x.id !== c.id && (x.brand === c.brand || x.city === c.city))).slice(0, 3);
  $('#detailView').innerHTML = `
    <button class="back" id="backBtn">${ICONS.back} رجوع للنتائج</button>
    <div class="crumbs"><span>الرئيسية</span><span>/</span><span>سيارات مستعملة</span><span>/</span><b>${c.brand} ${c.model} ${c.year}</b></div>
    <div class="dgrid">
      <div>
        <div class="dmain">
          <div class="dhero">${photo}<div class="badges">${badgeHTML(c)}</div></div>
          <div class="dbody">
            <h2 class="dtitle">${c.brand} ${c.model} ${c.year}</h2>
            <div class="dsub">${c.trim || ''} — ${c.city}</div>
            <div class="specgrid">
              <div><span>سنة الصنع</span><b class="num">${c.year}</b></div>
              <div><span>الكيلومترات</span><b class="num">${fmt(c.km)} كم</b></div>
              <div><span>ناقل الحركة</span><b>${c.gear}</b></div>
              <div><span>الوقود</span><b>${c.fuel}</b></div>
              <div><span>المدينة</span><b>${c.city}</b></div>
              <div><span>الحالة</span><b>${c.cond === 'new' ? 'جديدة' : 'مستعملة'}</b></div>
            </div>
            <div class="dsec"><h3>وصف البائع</h3><p>${c.desc || 'لم يكتب البائع وصفًا للعربية.'}</p></div>
          </div>
        </div>

        ${related.length ? `<div class="dsec" style="margin-top:22px"><h3 style="font-size:16px;margin-bottom:12px">عربيات مشابهة</h3>
          <div class="grid">${related.map(cardHTML).join('')}</div></div>` : ''}
      </div>

      <div class="dside">
        <div class="sidecard">
          <div class="lbl">السعر المطلوب</div>
          <div class="big num">${fmt(c.price)} <span>ج.م</span></div>
          ${c.monthly ? `<div class="mon">قسط شهري يبدأ من <b class="num">${fmt(c.monthly)}</b> ج.م — حتى 60 شهرًا</div>` : `<div class="mon">تواصل مع البائع لمناقشة السعر</div>`}
          <div class="sidebtns">
            <button class="btn wa" data-act="wa">${ICONS.wa} واتساب البائع</button>
            <button class="btn navy" data-act="call">${ICONS.phone} اتصل بالبائع</button>
          </div>
          <div class="note">السعر والبيانات مسئولية البائع. بننصح دائمًا بمعاينة العربية وفحصها قبل الدفع.</div>
        </div>
        <div class="sidecard">
          <div class="seller">
            <span class="av">${(c.dealer || 'م').trim().charAt(0)}</span>
            <div>
              <div class="nm">${c.dealer || 'بائع خاص'}</div>
              ${c.verified ? `<div class="vf">${ICONS.check} موثّق على أوتو إيجيبت</div>` : ''}
            </div>
          </div>
          <div class="note" style="border-top:0;padding-top:10px;margin-top:10px">رقم التواصل: <b class="num">${c.phone || '—'}</b></div>
        </div>
      </div>
    </div>`;
  $('#listView').classList.add('hidden');
  $('#detailView').classList.remove('hidden');
  window.scrollTo({ top: 0 });
  history.replaceState(null, '', '#car-' + c.id);
}

function showList() {
  $('#detailView').classList.add('hidden');
  $('#listView').classList.remove('hidden');
  if (location.hash.startsWith('#car-')) history.replaceState(null, '', location.pathname);
}

/* ---------------- add listing ---------------- */
let pendingPhoto = null;

function openAdd() {
  $('#addModal').classList.remove('hidden');
  document.body.style.overflow = 'hidden';
}
function closeAdd() {
  $('#addModal').classList.add('hidden');
  document.body.style.overflow = '';
}

function toast(msg) {
  const t = $('#toast');
  $('#toastText').textContent = msg;
  t.classList.remove('hidden');
  clearTimeout(toast._t);
  toast._t = setTimeout(() => t.classList.add('hidden'), 3200);
}

function handleSubmit(e) {
  e.preventDefault();
  const form = $('#addForm');
  const v = k => (form[k] ? form[k].value.trim() : '');
  let ok = true;
  const setBad = (id, bad) => { $(id).closest('.field2').classList.toggle('bad', bad); if (bad) ok = false; };

  setBad('#fBrand', !v('brand'));
  setBad('#fModel', !v('model'));
  const year = parseInt(v('year'), 10);
  setBad('#fYear', !(year >= 1990 && year <= 2027));
  const price = parseInt(v('price'), 10);
  setBad('#fPrice', !(price >= 10000));
  const km = parseInt(v('km'), 10);
  setBad('#fKm', !(km >= 0 && km <= 2000000));
  const phoneOk = /^[+()\s\d-]{8,20}$/.test(v('phone')) && v('phone').replace(/\D/g, '').length >= 8 && v('phone').replace(/\D/g, '').length <= 15;
  setBad('#fPhone', !phoneOk);

  if (!ok) { $('.field2.bad')?.scrollIntoView({ block: 'center', behavior: 'smooth' }); return; }

  const car = {
    id: 'u' + Date.now(),
    brand: v('brand'), model: v('model'), year, trim: v('trim') || 'الفئة غير محددة',
    km, price, monthly: null, priceNegotiable: true,
    gear: v('gear'), fuel: v('fuel'), city: v('city'),
    dealer: 'بائع خاص', verified: false, photos: pendingPhoto ? 1 : 0,
    img: pendingPhoto || '', badges: [], cond: 'used',
    phone: v('phone'), desc: v('desc'),
    createdAt: Date.now(), mine: true
  };
  userCars.unshift(car);
  saveUserCars(userCars);

  form.reset();
  pendingPhoto = null;
  const prev = $('#fPrev');
  prev.style.display = 'none'; prev.src = '';
  closeAdd();
  renderBrands(); renderCities(); render();
  toast('تم نشر إعلانك — ظاهر في أول النتائج');
  openDetail(car.id);
}

/* ---------------- events ---------------- */
function bind() {
  $('#grid').addEventListener('click', e => {
    const fav = e.target.closest('[data-fav]');
    if (fav) {
      e.stopPropagation();
      const id = fav.dataset.fav;
      favs.has(id) ? favs.delete(id) : favs.add(id);
      saveFavs(); render();
      return;
    }
    const act = e.target.closest('[data-act]');
    if (act) { e.stopPropagation(); toast('التواصل مع البائع متاح بعد تسجيل الدخول'); return; }
    const card = e.target.closest('.card');
    if (card) openDetail(card.dataset.id);
  });

  $('#detailView').addEventListener('click', e => {
    if (e.target.closest('#backBtn')) { showList(); return; }
    const act = e.target.closest('[data-act]');
    if (act) { toast('التواصل مع البائع متاح بعد تسجيل الدخول'); return; }
    const card = e.target.closest('.card');
    if (card) openDetail(card.dataset.id);
  });

  $('#q').addEventListener('input', e => { state.q = e.target.value.trim(); render(); });
  $('#searchBtn').addEventListener('click', () => { state.q = $('#q').value.trim(); render(); });
  $('#condSelect').addEventListener('change', e => { state.cond = e.target.value; renderBrands(); render(); });
  $('#sort').addEventListener('change', e => { state.sort = e.target.value; render(); });
  $('#citySel').addEventListener('change', e => { state.city = e.target.value; render(); });

  ['yearFrom', 'yearTo', 'priceFrom', 'priceTo', 'kmMax'].forEach(id => {
    $('#' + id).addEventListener('input', e => {
      const n = parseInt(e.target.value, 10);
      state[id] = isNaN(n) ? null : n;
      render();
    });
  });

  $('#brandList').addEventListener('change', e => {
    if (e.target.name !== 'brand') return;
    e.target.checked ? state.brands.add(e.target.value) : state.brands.delete(e.target.value);
    e.target.closest('.opt').classList.toggle('sel', e.target.checked);
    render();
  });

  $('#fuelList').addEventListener('change', e => {
    if (e.target.name !== 'fuel') return;
    e.target.checked ? state.fuels.add(e.target.value) : state.fuels.delete(e.target.value);
    e.target.closest('.opt').classList.toggle('sel', e.target.checked);
    render();
  });

  $$('input[name="gear"]').forEach(cb => cb.addEventListener('change', () => {
    cb.checked ? state.gears.add(cb.value) : state.gears.delete(cb.value);
    cb.closest('.opt').classList.toggle('sel', cb.checked);
    render();
  }));

  $('#chips').addEventListener('click', e => {
    const chip = e.target.closest('.chip');
    if (!chip) return;
    const k = chip.dataset.chip;
    $$('#chips .chip').forEach(c => c.classList.remove('on'));
    chip.classList.add('on');
    state.brands.clear(); state.priceTo = null; state.kmMax = null; state.q = '';
    $('#q').value = ''; $('#priceTo').value = ''; $('#kmMax').value = '';
    if (k === 'price-500') state.priceTo = 500000;
    else if (k === 'km-100') state.kmMax = 100000;
    else if (k !== 'all') state.brands.add(k);
    renderBrands(); render();
  });

  const reset = () => {
    state.q = ''; state.brands.clear(); state.gears.clear(); state.fuels.clear();
    state.yearFrom = state.yearTo = state.priceFrom = state.priceTo = state.kmMax = null;
    state.city = ''; favOnly = false;
    ['#q', '#yearFrom', '#yearTo', '#priceFrom', '#priceTo', '#kmMax'].forEach(s => { if ($(s)) $(s).value = ''; });
    $('#citySel').value = '';
    $$('input[type=checkbox]').forEach(cb => { cb.checked = false; cb.closest('.opt')?.classList.remove('sel'); });
    $$('#chips .chip').forEach((c, i) => c.classList.toggle('on', i === 0));
    renderBrands(); render();
  };
  $('#resetBtn').addEventListener('click', reset);
  $('#resetBtn2').addEventListener('click', reset);
  $('#applyBtn').addEventListener('click', () => {
    render();
    document.querySelector('.grid')?.scrollIntoView({ behavior: 'smooth', block: 'start' });
  });

  $('#favBtn').addEventListener('click', () => {
    favOnly = !favOnly;
    render();
    toast(favOnly ? 'بتعرض المفضلة بس' : 'رجعت لكل السيارات');
  });

  $('#logo').addEventListener('click', showList);
  ['#navSell', '#topSell'].forEach(s => $(s).addEventListener('click', e => { e.preventDefault(); openAdd(); }));
  $('#closeModal').addEventListener('click', closeAdd);
  $('#cancelForm').addEventListener('click', closeAdd);
  $('#addModal').addEventListener('click', e => { if (e.target.id === 'addModal') closeAdd(); });
  document.addEventListener('keydown', e => { if (e.key === 'Escape') closeAdd(); });
  $('#addForm').addEventListener('submit', handleSubmit);

  $('#fPhoto').addEventListener('change', e => {
    const f = e.target.files && e.target.files[0];
    if (!f) return;
    if (f.size > 2.5 * 1024 * 1024) { toast('الصورة كبيرة — اختار صورة أقل من 2.5 ميجا'); e.target.value = ''; return; }
    const r = new FileReader();
    r.onload = () => {
      pendingPhoto = r.result;
      const p = $('#fPrev'); p.src = pendingPhoto; p.style.display = 'block';
    };
    r.readAsDataURL(f);
  });

  window.addEventListener('hashchange', () => {
    if (location.hash.startsWith('#car-')) openDetail(location.hash.slice(5));
    else showList();
  });
}

/* ---------------- boot ---------------- */
renderBrands();
renderFuels();
renderCities();
render();
bind();

if (location.hash.startsWith('#car-')) openDetail(location.hash.slice(5));
