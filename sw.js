// Hust Desk service worker: cache the app shell; network-first for data.
const SHELL = 'hust-shell-v1';
const DATA = 'hust-data-v1';
const ASSETS = ['./','./index.html','./manifest.webmanifest','./data.json','./icons/icon-192.png','./icons/icon-512.png'];
self.addEventListener('install', e => { e.waitUntil(caches.open(SHELL).then(c => c.addAll(ASSETS)).then(() => self.skipWaiting())); });
self.addEventListener('activate', e => { e.waitUntil(caches.keys().then(ks => Promise.all(ks.filter(k => k !== SHELL && k !== DATA).map(k => caches.delete(k)))).then(() => self.clients.claim())); });
self.addEventListener('fetch', e => {
  const u = new URL(e.request.url);
  if (u.hostname.includes('githubusercontent.com') || u.pathname.endsWith('/data.json')) {
    e.respondWith(fetch(e.request).then(r => { const c = r.clone(); caches.open(DATA).then(x => x.put(e.request, c)); return r; }).catch(() => caches.match(e.request)));
    return;
  }
  if (e.request.method === 'GET') e.respondWith(caches.match(e.request).then(h => h || fetch(e.request)));
});
