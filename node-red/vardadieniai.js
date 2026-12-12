// Lithuanian name days (vardadieniai). Data: https://dovanasuvardu.lt/vardadieniai/ (CC BY-SA 4.0)
const DATA = require("./vardadieniai.json");
const pad = (n) => String(n).padStart(2, "0");

function namesOn(date) {
  return DATA[pad(date.getMonth() + 1) + "-" + pad(date.getDate())] || [];
}

function daysFor(name) {
  return Object.keys(DATA).filter((k) => DATA[k].includes(name)).sort();
}

module.exports = function (RED) {
  function VardadieniaiNode(config) {
    RED.nodes.createNode(this, config);
    const node = this;
    node.on("input", function (msg, send, done) {
      const p = msg.payload;
      if (typeof p === "string" && p && !/^\d{4}-\d{2}-\d{2}/.test(p)) {
        msg.payload = daysFor(p.trim());
      } else {
        const d = p instanceof Date ? p : typeof p === "number" || (typeof p === "string" && p) ? new Date(p) : new Date();
        msg.payload = namesOn(isNaN(d) ? new Date() : d);
      }
      send(msg);
      if (done) done();
    });
  }
  RED.nodes.registerType("vardadieniai", VardadieniaiNode);
};
module.exports.namesOn = namesOn;
module.exports.daysFor = daysFor;
