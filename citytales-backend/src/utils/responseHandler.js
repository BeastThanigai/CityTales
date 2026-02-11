

// src/utils/responseHandler.js
exports.success = (res, data, message = 'OK', status = 200) =>
res.status(status).json({ message, data });


exports.error = (res, message = 'Error', status = 500) =>
res.status(status).json({ message });